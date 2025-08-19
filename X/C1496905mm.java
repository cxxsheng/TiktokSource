package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1496905mm {
    public static final void LIZ(FragmentManager fm, String tag, int i, Function0<? extends Fragment> initial) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(initial, "initial");
        Fragment fragmentFindFragmentByTag = fm.findFragmentByTag(tag);
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = initial.invoke();
        }
        if (!fragmentFindFragmentByTag.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
            fragmentTransactionBeginTransaction.add(i, fragmentFindFragmentByTag, tag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
