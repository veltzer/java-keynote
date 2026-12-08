package org.meta.keynote;

import com.beust.jcommander.JCommander;
import com.beust.jcommander.Parameter;
import com.beust.jcommander.ParameterException;
import com.beust.jcommander.Parameters;

public abstract class JCommanderContainer {
	public static class CommandMain {
		@Parameter(names = "--help", help = true)
		private boolean help;
	}
	private static CommandMain commandMain;
	private static CommandProcess commandProcess;
	private static CommandListFonts commandListFonts;
	private static JCommander jc;
	public static CommandMain getCommandMain() {
		return commandMain;
	}
	@Parameters(commandDescription = "Transform xml file to pdf")
	public static class CommandProcess {
		@Parameter(names = "--input", description = "XML Input file name", required = true)
		private String input;
		@Parameter(names = "--output", description = "PDF Ouput file name", required = true)
		private String output;
		public String getInput() {
			return input;
		}
		public String getOutput() {
			return output;
		}
	}
	public static CommandProcess getCommandProcess() {
		return commandProcess;
	}
	@Parameters(commandDescription = "List all fonts")
	public static class CommandListFonts {
	}
	public static CommandListFonts getCommandListFonts() {
		return commandListFonts;
	}
	public static JCommander getJc() {
		return jc;
	}
	public static void process(String[] args) {
		commandMain = new CommandMain();
		jc = new JCommander(commandMain);
		commandProcess = new CommandProcess();
		jc.addCommand("process", commandProcess);
		commandListFonts = new CommandListFonts();
		jc.addCommand("listfonts", commandListFonts);
		try {
			jc.parse(args);
		} catch (ParameterException ex) {
			System.err.println(ex.getMessage());
			jc.usage();
			System.exit(1);
		}
		if (commandMain.help) {
			jc.usage();
			System.exit(1);
		}
		/*
		System.out.println(jc.getParsedCommand());
		System.out.println(commandProcess.input);
		System.out.println(commandProcess.output);
		*/
	}
}
