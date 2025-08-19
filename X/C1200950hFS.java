package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hFS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200950hFS {
    public static final void LIZ(String str, FragmentActivity activity, SearchBottomDialogFragment searchBottomDialogFragment) {
        Intrinsics.checkNotNullParameter(searchBottomDialogFragment, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!searchBottomDialogFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(searchBottomDialogFragment, str);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
