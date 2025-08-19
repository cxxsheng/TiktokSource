package X;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564210Lxo {
    public static String LIZIZ;
    public static String LIZJ;
    public static final TreeMap<String, TreeSet<String>> LIZ = new TreeMap<>();
    public static final Map<Integer, Boolean> LIZLLL = new LinkedHashMap();
    public static final Map<Integer, Handler> LJ = new LinkedHashMap();
    public static final C564220Lxp LJFF = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0Lxp
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentCreated(FragmentManager fm, Fragment f, Bundle bundle) {
            FragmentActivity fragmentActivityM80getActivity;
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentCreated(fm, f, bundle);
            if (f.m80getActivity() == null) {
                fragmentActivityM80getActivity = null;
            } else {
                fragmentActivityM80getActivity = f.m80getActivity();
            }
            Intrinsics.checkNotNull(fragmentActivityM80getActivity);
            String name = fragmentActivityM80getActivity.getClass().getName();
            String name2 = f.getClass().getName();
            TreeMap<String, TreeSet<String>> treeMap = C564210Lxo.LIZ;
            Intrinsics.checkNotNull(name);
            Intrinsics.checkNotNull(name2);
            C564210Lxo.LIZ(name, name2);
        }
    };
    public static final FragmentManagerFragmentLifecycleCallbacksC564230Lxq LJI = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0Lxq
        @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentCreated(android.app.FragmentManager fragmentManager, android.app.Fragment fragment, Bundle bundle) {
            Activity activity;
            super.onFragmentCreated(fragmentManager, fragment, bundle);
            if (fragment != null && fragment.getActivity() != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            Intrinsics.checkNotNull(activity);
            String name = activity.getClass().getName();
            Intrinsics.checkNotNull(fragment);
            String name2 = fragment.getClass().getName();
            TreeMap<String, TreeSet<String>> treeMap = C564210Lxo.LIZ;
            Intrinsics.checkNotNull(name);
            Intrinsics.checkNotNull(name2);
            C564210Lxo.LIZ(name, name2);
        }
    };

    public static void LIZ(String str, String str2) {
        TreeMap<String, TreeSet<String>> treeMap = LIZ;
        if (treeMap.get(str) == null) {
            treeMap.put(str, new TreeSet<>());
        }
        TreeSet<String> treeSet = treeMap.get(str);
        if (treeSet != null) {
            treeSet.add(str2);
        }
    }
}
