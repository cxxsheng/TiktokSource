package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DWT, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWT {
    public static C2272481DqN LIZ(FragmentActivity fragmentActivity, Fragment fragment) {
        FragmentManager childFragmentManager;
        final C2272481DqN c2272481DqN;
        FragmentManager fragmentManager;
        if (fragmentActivity == null || (childFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            Intrinsics.checkNotNull(fragment);
            childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment!!.childFragmentManager");
        }
        String str = C2272481DqN.j;
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(str);
        if (!(fragmentFindFragmentByTag instanceof C2272481DqN) || (c2272481DqN = (C2272481DqN) fragmentFindFragmentByTag) == null) {
            c2272481DqN = new C2272481DqN();
            c2272481DqN.c = fragment;
            if (fragment != null && (fragmentManager = fragment.getFragmentManager()) != null) {
                fragmentManager.registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0DWU
                    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                    public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
                        Intrinsics.checkNotNullParameter(fm, "fm");
                        Intrinsics.checkNotNullParameter(f, "f");
                        if (f == c2272481DqN.c) {
                            fm.unregisterFragmentLifecycleCallbacks(this);
                            FragmentTransaction fragmentTransactionBeginTransaction = f.getChildFragmentManager().beginTransaction();
                            fragmentTransactionBeginTransaction.remove(c2272481DqN);
                            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                            C2272481DqN c2272481DqN2 = c2272481DqN;
                            Iterator<Function0<Unit>> it = c2272481DqN2.g.iterator();
                            while (it.hasNext()) {
                                it.next().invoke();
                            }
                            c2272481DqN2.g.clear();
                        }
                    }
                }, false);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(c2272481DqN, str);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
        return c2272481DqN;
    }
}
