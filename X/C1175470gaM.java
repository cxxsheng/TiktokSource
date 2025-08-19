package X;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.search.common.ECSearchDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175470gaM {
    public static final void LIZ(FragmentManager manager, ECSearchDialogFragment eCSearchDialogFragment) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(eCSearchDialogFragment, "<this>");
        Intrinsics.checkNotNullParameter(manager, "manager");
        C1175570gaW.LIZ(eCSearchDialogFragment, Boolean.FALSE, "mDismissed");
        C1175570gaW.LIZ(eCSearchDialogFragment, Boolean.TRUE, "mShownByMe");
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(eCSearchDialogFragment, "ec_search_dialog_fragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
