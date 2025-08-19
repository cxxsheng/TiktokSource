package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.comment.aiclone.AiReplyInfoGuideDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566010M1s {
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager, Bundle bundle, InterfaceC566040M1v dismissListener) {
        AiReplyInfoGuideDialog aiReplyInfoGuideDialog;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ai_reply_info_guide");
        if (!(fragmentFindFragmentByTag instanceof AiReplyInfoGuideDialog) || (aiReplyInfoGuideDialog = (AiReplyInfoGuideDialog) fragmentFindFragmentByTag) == null) {
            aiReplyInfoGuideDialog = new AiReplyInfoGuideDialog();
        }
        if (bundle != null) {
            aiReplyInfoGuideDialog.setArguments(bundle);
        }
        if (!aiReplyInfoGuideDialog.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(aiReplyInfoGuideDialog, "ai_reply_info_guide");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            aiReplyInfoGuideDialog.setListener(dismissListener);
        }
    }
}
