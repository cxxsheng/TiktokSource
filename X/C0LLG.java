package X;

import O.O;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.dialog.CloseFriendsSelectDialog;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LLG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LLG {
    public static CloseFriendsSelectDialog LIZ(FragmentManager fragmentManager, CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig) {
        CloseFriendsSelectDialog closeFriendsSelectDialog;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        C117Y c117y = new C117Y(closeFriendsInviteDialogConfig, BrandService.INSTANCE.getString(SettingsManager.getInstance().getStringValue("close_friends_select_alert_sub_title", "更新密友清单不会告知对方，且会对所有密友可见的内容生效"), BrandService.LIZIZ), new ALambdaS843S0100000_12(fragmentManager, 60));
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("CloseFriendsSelectDialog");
        if (!(fragmentFindFragmentByTag instanceof CloseFriendsSelectDialog) || (closeFriendsSelectDialog = (CloseFriendsSelectDialog) fragmentFindFragmentByTag) == null) {
            closeFriendsSelectDialog = new CloseFriendsSelectDialog();
        }
        closeFriendsSelectDialog.cfSelectPanelParams = c117y;
        try {
            if (!closeFriendsSelectDialog.isAdded()) {
                closeFriendsSelectDialog.show(fragmentManager, "CloseFriendsSelectDialog");
                return closeFriendsSelectDialog;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.di.clo65", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            String strC = O.C("CloseFriendsSelectDialog, e: ", e.getMessage());
            SocialLog socialLog = SocialLog.LIZ;
            SocialLog.LJ(6, "cf_select_panel", strC, e);
        }
        return closeFriendsSelectDialog;
    }
}
