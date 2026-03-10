package com;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CalcTest {
	@Test
	public void testAdd() {
		Calc c = new Calc();
		int r=c.add(2,3);
		assertEquals(7, r);
	}
}
