package org.example;

public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        int i=0;
        int j=0;
        int[] indecies= new int[2];
        for(i=0; i<nums.length-1;i++){
            for(j=i+1; j<=nums.length-1; j++){
                if(nums[i] + nums[j]== target){
                    indecies[0]=i;
                    indecies[1]=j;
                    break;
                }
            }

        }
        return indecies;
    }
    public static void main(String[] args) {
       int[] nums =new int[]{3,2,4};
       int target = 6;

       int[] result= TwoSum.twoSum(nums,target);
       for(int i: result)
           System.out.println(i);
    }


}
