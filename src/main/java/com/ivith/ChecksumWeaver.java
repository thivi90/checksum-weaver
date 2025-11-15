package com.ivith;

import java.nio.file.Path;

public class ChecksumWeaver {

	private Diff diff;
	

	public ChecksumWeaver(Diff diff) {
		super();
		this.diff = diff;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static ChecksumWeaver load(Path source, Path duplicate) {
		DiffBuilder diffBuilder = new DiffBuilder();
		Diff diff = diffBuilder.buildDiff(source, duplicate);
		return new ChecksumWeaver(diff);
	}
	

	public Diff getDiff() {
		return diff;
	}
	
	public Diff setDiff(Diff diff) {
		return this.diff = diff;
	}
	
}
