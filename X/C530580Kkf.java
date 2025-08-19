package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import java.lang.ref.WeakReference;

/* renamed from: X.0Kkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C530580Kkf {
    public DmtLoadingDialog LIZ;
    public WeakReference<InterfaceC530590Kkg> LIZIZ;

    public final void LIZ() {
        DmtLoadingDialog dmtLoadingDialog = this.LIZ;
        if (dmtLoadingDialog == null) {
            return;
        }
        dmtLoadingDialog.dismiss();
        this.LIZ = null;
        WeakReference<InterfaceC530590Kkg> weakReference = this.LIZIZ;
        if (weakReference != null) {
            weakReference.clear();
            this.LIZIZ = null;
        }
    }

    public final void LIZIZ(Context context) {
        DmtLoadingDialog dmtLoadingDialog = this.LIZ;
        if (dmtLoadingDialog != null && dmtLoadingDialog.isShowing()) {
            return;
        }
        DmtLoadingDialog dmtLoadingDialog2 = new DmtLoadingDialog(context, context.getString(R.string.__res_0x7f11b570));
        this.LIZ = dmtLoadingDialog2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog2);
    }
}
