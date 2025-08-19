package X;

import android.app.Activity;
import android.app.Dialog;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488130IyO {
    public boolean LIZ = true;
    public final InterfaceC488350Iyk LIZIZ;

    public C488130IyO(C488120IyN c488120IyN) {
        this.LIZIZ = c488120IyN;
    }

    public final void LIZ(int i, String str) {
        InterfaceC488350Iyk interfaceC488350Iyk = this.LIZIZ;
        if (interfaceC488350Iyk == null) {
            return;
        }
        interfaceC488350Iyk.callBackResult(i, str);
    }

    public final Dialog LIZIZ(Activity activity, String str) {
        if (activity == null) {
            return null;
        }
        final Dialog loadingDialog = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).getLoadingDialog(activity, str);
        BdpPool.postMain(1000L, new Runnable() { // from class: X.0Iye
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b.LIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
                }
            }
        });
        return loadingDialog;
    }
}
