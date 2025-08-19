package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.comment.ui.publish.PublishRiskCheckBottomSheetDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05EM, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05EM {
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager, Bundle bundle, C05EP dismissListener) {
        PublishRiskCheckBottomSheetDialogFragment publishRiskCheckBottomSheetDialogFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("CommentPublishRiskCheckBottomSheetDialogFragment");
        if (!(fragmentFindFragmentByTag instanceof PublishRiskCheckBottomSheetDialogFragment) || (publishRiskCheckBottomSheetDialogFragment = (PublishRiskCheckBottomSheetDialogFragment) fragmentFindFragmentByTag) == null) {
            publishRiskCheckBottomSheetDialogFragment = new PublishRiskCheckBottomSheetDialogFragment();
        }
        if (bundle != null) {
            publishRiskCheckBottomSheetDialogFragment.setArguments(bundle);
        }
        if (!publishRiskCheckBottomSheetDialogFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(publishRiskCheckBottomSheetDialogFragment, "CommentPublishRiskCheckBottomSheetDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            publishRiskCheckBottomSheetDialogFragment.setListener(dismissListener);
        }
    }
}
