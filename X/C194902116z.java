package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.116z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194902116z {
    public static BottomSheetDialogFragment LIZ(C194902116z c194902116z, FragmentManager fragmentManager, String enterFrom, CloseFriendsInviteDialogConfig config, Function0 function0, Function0 function02, Function0 function03, int i) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        if ((i & 16) != 0) {
            function02 = null;
        }
        if ((i & 32) != 0) {
            function03 = null;
        }
        c194902116z.getClass();
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(config, "config");
        C382980EtB.LIZ.getClass();
        if ((C117J.LIZ(config) && C8284035j.LIZ()) || !CloseFriendsRelationService.LIZIZ.LIZLLL()) {
            Bundle bundle = new Bundle();
            bundle.putString("enterFrom", enterFrom);
            bundle.putSerializable("dialog_config", config);
            String str = CloseFriendsInviteDialog.INVITE_FRAGMENT_TAG;
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            if ((fragmentFindFragmentByTag instanceof CloseFriendsInviteDialog) && fragmentFindFragmentByTag != null) {
                fragmentFindFragmentByTag.setArguments(bundle);
                return null;
            }
            CloseFriendsInviteDialog.hasWidgetGuideShow = false;
            CloseFriendsInviteDialog closeFriendsInviteDialog = new CloseFriendsInviteDialog();
            closeFriendsInviteDialog.setArguments(bundle);
            closeFriendsInviteDialog.dismissCallBack = function0;
            closeFriendsInviteDialog.successCallback = function02;
            closeFriendsInviteDialog.onPublishListener = function03;
            closeFriendsInviteDialog.publishBtnText = config.getPublishBtnText();
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(closeFriendsInviteDialog, str);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return closeFriendsInviteDialog;
        }
        return C0LLG.LIZ(fragmentManager, config);
    }
}
