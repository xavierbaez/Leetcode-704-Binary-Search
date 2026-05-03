public class Main {
    //704 Leetcode Binary Search
    public static void main(String[] args){
        int []nums = {-1,0,3,5,9,12};
        int target = 9;
        Solution sol = new Solution();
        int result = sol.search(nums, target);
        System.out.println(result);
    }
}

class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1; //5
        while( left <= right) {
            int mid = (left + right)/2; // 2 //4
            if (nums[mid] < target) {
                left = mid+1; //3
            }
            else if (nums[mid]== target) {
                return mid;
            }
            else {
                return -1;
            }
        }
        return -1;
    }
}