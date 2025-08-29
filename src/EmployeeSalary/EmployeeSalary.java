package EmployeeSalary;

public class EmployeeSalary
{
	
	int EmployeeLevel;
	double BasicPay;
	double BOA;
	double Bonus;
	double monthlyGross;
	double yearlyGross;
	double PF;
	double taxRate;
	double yearlyTax;
	double monthlyTax;
	double monthlySalary;
	
	
	void calculatePF()
	{
		PF = BasicPay * 0.12;
		System.out.println("PF"+PF);
	
	}
	
	void calculatemonthlyGross()
	{
		monthlyGross = (BasicPay + BOA + Bonus) - PF;
		System.out.println("monthlyGross"+monthlyGross);
	}
	
	void calculateyearlyGross()
	{
		yearlyGross =  monthlyGross * 12;
		System.out.println("YearlyGross"+yearlyGross);
	}
	
	void calculateyearlyTax()
	{
		if(yearlyGross <= 250000)
		{
			taxRate = 1.0;
			
		}
		else if(yearlyGross >250000 && yearlyGross <= 500000)
		{
			taxRate = 0.05;
		}
		else if(yearlyGross > 500000 && yearlyGross <= 750000)
		{
			taxRate = 0.10;
		}
		else if(yearlyGross > 750000 && yearlyGross <= 1000000)
		{
			taxRate = 0.15;
		}
		else if(yearlyGross > 1000000 && yearlyGross <= 1250000)
		{
			taxRate = 0.20;
		}
		else if(yearlyGross > 1250000 && yearlyGross <= 1500000)
		{
			taxRate = 0.25;
		}
		else if(yearlyGross > 1500000)
		{
			taxRate = 0.30;
		}
		
		yearlyTax = yearlyGross * taxRate;
		System.out.println("Yearly Tax"+yearlyTax);
	}
	
	void calculateMonthlyTax()
    {
		monthlyTax = yearlyTax/12;
		System.out.println("Monthly Tax"+monthlyTax);
 
    }
	
	void calculateMonthlySalary()
	{
		monthlySalary = monthlyGross - monthlyTax;
		System.out.println("MonthlySalary"+monthlySalary);
	}

    public static void main(String[] args)
    {
    	EmployeeSalary emp1 = new EmployeeSalary();
    	
    	emp1.BasicPay = 15000;
    	emp1.BOA = 17000;
    	emp1.Bonus = 4000;
    	
    	emp1.calculatePF();
    	emp1.calculatemonthlyGross();
    	emp1.calculateyearlyGross();
    	emp1.calculateyearlyTax();
    	emp1.calculateMonthlyTax();
    	emp1.calculateMonthlySalary(); 

    }
}