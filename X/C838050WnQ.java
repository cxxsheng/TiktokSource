package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.comment.aiclone.AiCloneFormatGuideDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838050WnQ {
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager, Bundle bundle, InterfaceC838070WnS dismissListener) {
        AiCloneFormatGuideDialog aiCloneFormatGuideDialog;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("jump_to_ai_clone_chat");
        if (!(fragmentFindFragmentByTag instanceof AiCloneFormatGuideDialog) || (aiCloneFormatGuideDialog = (AiCloneFormatGuideDialog) fragmentFindFragmentByTag) == null) {
            aiCloneFormatGuideDialog = new AiCloneFormatGuideDialog();
        }
        if (bundle != null) {
            aiCloneFormatGuideDialog.setArguments(bundle);
        }
        if (!aiCloneFormatGuideDialog.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(aiCloneFormatGuideDialog, "jump_to_ai_clone_chat");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            aiCloneFormatGuideDialog.setListener(dismissListener);
        }
    }
}
