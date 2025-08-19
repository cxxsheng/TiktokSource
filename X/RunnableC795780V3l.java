package X;

import Y.ACListenerS56S0100000_19;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.ui.dialog.NonMainlandDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0V3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC795780V3l implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C796440V5z a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIIJJI = new NonMainlandDialog(this.a.LIZ);
        C796440V5z c796440V5z = this.a;
        c796440V5z.LJIIJJI.setContentText(c796440V5z.LIZIZ(c796440V5z.LIZ));
        C796440V5z c796440V5z2 = this.a;
        c796440V5z2.LJIIJJI.setLeftButton(c796440V5z2.LIZ.getString(R.string.__res_0x7f116354), new ACListenerS56S0100000_19(this, 40));
        C796440V5z c796440V5z3 = this.a;
        c796440V5z3.LJIIJJI.setRightButton(c796440V5z3.LIZ.getString(R.string.__res_0x7f116353), new ACListenerS56S0100000_19(this, 41));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.a.LJIIJJI);
    }

    public RunnableC795780V3l(C796440V5z c796440V5z) {
        this.a = c796440V5z;
    }
}
