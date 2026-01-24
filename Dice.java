package com;

import java.util.Random;
import java.util.Scanner;

public class Dice {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to dice Game");
		System.out.println("Your intial score is 0");
	    boolean play = true;
		int value=0;
	    while(play) {
	    	System.out.println("Enter 9 to Roll the Dice");
	 		 int num = sc.nextInt();

	    	     if(num==9) {
	    	    	 
	    		 Random obj = new Random();
	    		 int diceValue= obj.nextInt(1,7);
	    		 System.out.println("Your dice value is:  " +diceValue);
	    		 value+=diceValue;
	    		 if(diceValue ==1) {
	    			 System.out.println("You are out of Game");
	    			 play = false;

	    		 }
	    		 System.out.println("Your final score is :  "+value);
	    	     }
	    	     
	    		    	
	    }
	}

}
