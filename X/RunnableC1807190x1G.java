package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.InnerEventHelper;

/* renamed from: X.0x1G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1807190x1G implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1807180x1F a;

    @Override // java.lang.Runnable
    public final void run() {
        C1807180x1F c1807180x1F = this.a;
        Dialog loadingDialog = c1807180x1F.LIZIZ;
        if (loadingDialog == null) {
            Activity activity = c1807180x1F.LIZ;
            if (activity != null && !activity.isFinishing()) {
                loadingDialog = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).getLoadingDialog(c1807180x1F.LIZ, UIUtils.getString(c1807180x1F.LIZ, R.string.bdpapp_m_generating_publish_content));
                if (loadingDialog != null) {
                    loadingDialog.setCanceledOnTouchOutside(false);
                }
            } else {
                loadingDialog = null;
            }
        }
        c1807180x1F.LIZIZ = loadingDialog;
        Dialog dialog = this.a.LIZIZ;
        if (dialog == null) {
            return;
        }
        dialog.setCancelable(true);
        this.a.LIZIZ.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0x1I
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C1807180x1F c1807180x1F2 = this.a.a;
                c1807180x1F2.LIZJ = false;
                InnerEventHelper.mpShareWindow(c1807180x1F2.LJIIIZ, c1807180x1F2.LJFF, c1807180x1F2.LJII, c1807180x1F2.LJ, c1807180x1F2.LJI, "cancel", c1807180x1F2.LJIIIIZZ, null);
                InterfaceC1807230x1K interfaceC1807230x1K = this.a.a.LIZLLL;
                if (interfaceC1807230x1K != null) {
                    interfaceC1807230x1K.onCancel();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.a.LIZIZ);
        InterfaceC1807230x1K interfaceC1807230x1K = this.a.LIZLLL;
        if (interfaceC1807230x1K != null) {
            interfaceC1807230x1K.onShow();
        }
        this.a.LIZJ = true;
    }

    public RunnableC1807190x1G(C1807180x1F c1807180x1F) {
        this.a = c1807180x1F;
    }
}
