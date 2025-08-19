package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1805770wyy implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1805760wyx a;

    @Override // java.lang.Runnable
    public final void run() {
        C1805760wyx c1805760wyx = this.a;
        Dialog loadingDialog = c1805760wyx.LIZIZ;
        if (loadingDialog == null) {
            Activity activity = c1805760wyx.LIZ;
            if (activity != null && !activity.isFinishing()) {
                loadingDialog = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(c1805760wyx.LIZ, UIUtils.getString(c1805760wyx.LIZ, R.string.__res_0x7f115c9d));
                if (loadingDialog != null) {
                    loadingDialog.setCanceledOnTouchOutside(false);
                }
            } else {
                loadingDialog = null;
            }
        }
        c1805760wyx.LIZIZ = loadingDialog;
        Dialog dialog = this.a.LIZIZ;
        if (dialog == null) {
            return;
        }
        dialog.setCancelable(true);
        this.a.LIZIZ.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0wz0
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C1805760wyx c1805760wyx2 = this.a.a;
                c1805760wyx2.LIZJ = false;
                C482310Ip0.LJJJIL(c1805760wyx2.LJIIIZ, c1805760wyx2.LJFF, c1805760wyx2.LJII, c1805760wyx2.LJ, c1805760wyx2.LJI, c1805760wyx2.LJIIIIZZ);
                InterfaceC1805810wz2 interfaceC1805810wz2 = this.a.a.LIZLLL;
                if (interfaceC1805810wz2 != null) {
                    interfaceC1805810wz2.onCancel(dialogInterface);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.a.LIZIZ);
        C1805760wyx c1805760wyx2 = this.a;
        InterfaceC1805810wz2 interfaceC1805810wz2 = c1805760wyx2.LIZLLL;
        if (interfaceC1805810wz2 != null) {
            interfaceC1805810wz2.onShow(c1805760wyx2.LIZIZ);
        }
        this.a.LIZJ = true;
    }

    public RunnableC1805770wyy(C1805760wyx c1805760wyx) {
        this.a = c1805760wyx;
    }
}
