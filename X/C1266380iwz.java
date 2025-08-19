package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* renamed from: X.0iwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266380iwz extends FragmentManager.FragmentLifecycleCallbacks {
    public static C1266380iwz b;
    public String a = "";

    public static C1266380iwz LIZ() {
        if (b == null) {
            synchronized (C1266380iwz.class) {
                if (b == null) {
                    b = new C1266380iwz();
                }
            }
        }
        return b;
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        this.a = fragment.getClass().getName();
    }
}
