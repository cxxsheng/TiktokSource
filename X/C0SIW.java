package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SIW, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SIW {
    public final Integer LIZ;
    public FragmentActivity LIZIZ;

    public C0SIW(Integer num) {
        this.LIZ = num;
    }

    public static void LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() != null) {
            FragmentActivity activity = fragment.getActivity();
            Intrinsics.checkNotNull(activity);
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(fragment.getClass().getCanonicalName());
            if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragment);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
    }
}
