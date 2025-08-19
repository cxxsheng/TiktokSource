package X;

import android.app.FragmentManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ikB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258440ikB {
    public static final TreeMap<String, TreeSet<String>> LIZ = new TreeMap<>();
    public static final C1258420ik9 LIZIZ = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0ik9
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            FragmentActivity fragmentActivityM80getActivity;
            super.onFragmentDestroyed(fragmentManager, fragment);
            if (fragment.m80getActivity() == null) {
                fragmentActivityM80getActivity = null;
            } else {
                fragmentActivityM80getActivity = fragment.m80getActivity();
                if (fragmentActivityM80getActivity == null) {
                }
                fragmentActivityM80getActivity.getClass();
            }
            Intrinsics.throwNpe();
            fragmentActivityM80getActivity.getClass();
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
            FragmentActivity fragmentActivityM80getActivity;
            super.onFragmentResumed(fragmentManager, fragment);
            if (fragment.m80getActivity() == null) {
                fragmentActivityM80getActivity = null;
            } else {
                fragmentActivityM80getActivity = fragment.m80getActivity();
                if (fragmentActivityM80getActivity == null) {
                }
                String activityName = fragmentActivityM80getActivity.getClass().getName();
                String name = fragment.getClass().getName();
                TreeMap<String, TreeSet<String>> treeMap = C1258440ikB.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(activityName, "activityName");
                C1258440ikB.LIZ(activityName, name);
            }
            Intrinsics.throwNpe();
            String activityName2 = fragmentActivityM80getActivity.getClass().getName();
            String name2 = fragment.getClass().getName();
            TreeMap<String, TreeSet<String>> treeMap2 = C1258440ikB.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(activityName2, "activityName");
            C1258440ikB.LIZ(activityName2, name2);
        }
    };
    public static final FragmentManagerFragmentLifecycleCallbacksC1258450ikC LIZJ = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0ikC
        @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(android.app.FragmentManager fragmentManager, android.app.Fragment fragment) {
            super.onFragmentDestroyed(fragmentManager, fragment);
        }

        @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentResumed(android.app.FragmentManager fragmentManager, android.app.Fragment fragment) {
            super.onFragmentResumed(fragmentManager, fragment);
        }
    };

    public static void LIZ(String str, String str2) {
        TreeSet<String> treeSet;
        TreeMap<String, TreeSet<String>> treeMap = LIZ;
        if (treeMap.get(str) == null) {
            treeMap.put(str, new TreeSet<>());
        }
        if (str2 != null && (treeSet = treeMap.get(str)) != null) {
            treeSet.add(str2);
        }
    }
}
