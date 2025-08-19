package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D51, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D51 {
    public static C0D52 LIZ(FragmentActivity fragmentActivity, Fragment fragment) {
        FragmentManager childFragmentManager;
        final C0D52 c0d52;
        FragmentManager fragmentManager;
        if (fragmentActivity == null || (childFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            Intrinsics.checkNotNull(fragment);
            childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment!!.childFragmentManager");
        }
        String str = C0D52.h;
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(str);
        if (!(fragmentFindFragmentByTag instanceof C0D52) || (c0d52 = (C0D52) fragmentFindFragmentByTag) == null) {
            c0d52 = new C0D52();
            c0d52.c = fragment;
            if (fragment != null && (fragmentManager = fragment.getFragmentManager()) != null) {
                fragmentManager.registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0D1x
                    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                    public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
                        Intrinsics.checkNotNullParameter(fm, "fm");
                        Intrinsics.checkNotNullParameter(f, "f");
                        if (f == c0d52.c) {
                            fm.unregisterFragmentLifecycleCallbacks(this);
                            FragmentTransaction fragmentTransactionBeginTransaction = f.getChildFragmentManager().beginTransaction();
                            fragmentTransactionBeginTransaction.remove(c0d52);
                            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                            C0D52 c0d522 = c0d52;
                            Iterator<Function0<Unit>> it = c0d522.e.iterator();
                            while (it.hasNext()) {
                                it.next().invoke();
                            }
                            c0d522.e.clear();
                        }
                    }
                }, false);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(c0d52, str);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
        return c0d52;
    }
}
