package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.mobile.v3.widget.ProfileAvatarBottomDialog;
import kotlin.jvm.internal.ALambdaS588S0200000_12;

/* renamed from: X.05pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1516005pr {
    public final InterfaceC2201201Ayh LIZ = C19512111Fk.LIZIZ.newAvatarPresenter();
    public ProfileAvatarBottomDialog LIZIZ;

    public final void LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        if (this.LIZIZ == null) {
            ProfileAvatarBottomDialog profileAvatarBottomDialog = new ProfileAvatarBottomDialog(fragmentActivity);
            this.LIZIZ = profileAvatarBottomDialog;
            profileAvatarBottomDialog.setOnItemClickCallback(new ALambdaS588S0200000_12(this, fragmentActivity, 17));
        }
        ProfileAvatarBottomDialog profileAvatarBottomDialog2 = this.LIZIZ;
        if (profileAvatarBottomDialog2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(profileAvatarBottomDialog2);
        }
    }
}
