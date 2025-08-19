package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.sdk.account.dialog.AccountTipsDialog;

/* renamed from: X.0VP8, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0VP8 {
    public abstract boolean LIZ(int i);

    public abstract boolean LIZJ(String str, String str2);

    public boolean LIZLLL(C07LF c07lf) {
        Activity activityLIZ = C804190VZu.LIZ();
        if (activityLIZ != null && !activityLIZ.isFinishing()) {
            AccountTipsDialog accountTipsDialog = new AccountTipsDialog(activityLIZ);
            accountTipsDialog.setDialogParams(c07lf);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(accountTipsDialog);
            return true;
        }
        return false;
    }

    public void LIZIZ(Context context, String str, boolean z, C805030VbG c805030VbG) {
        c805030VbG.LIZ(new C0VTJ());
    }
}
