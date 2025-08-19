package X;

import Y.ACListenerS56S0100000_19;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.ui.dialog.NonMainlandDialog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0V3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC795790V3m implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C796440V5z a;

    @Override // java.lang.Runnable
    public final void run() {
        C796440V5z c796440V5z = this.a;
        if (c796440V5z.LIZ == null) {
            return;
        }
        c796440V5z.LJIIJ = new NonMainlandDialog(this.a.LIZ);
        C796440V5z c796440V5z2 = this.a;
        c796440V5z2.LJIIJ.setTitleText(c796440V5z2.LIZ.getString(R.string.__res_0x7f116351));
        C796440V5z c796440V5z3 = this.a;
        c796440V5z3.LJIIJ.setContentText(c796440V5z3.LIZ.getString(R.string.__res_0x7f11634f));
        C796440V5z c796440V5z4 = this.a;
        c796440V5z4.LJIIJ.setLeftButton(c796440V5z4.LIZ.getString(R.string.__res_0x7f116352), new ACListenerS56S0100000_19(this, 37));
        C796440V5z c796440V5z5 = this.a;
        c796440V5z5.LJIIJ.setRightButton(c796440V5z5.LIZ.getString(R.string.__res_0x7f116350), new ACListenerS56S0100000_19(this, 38));
        this.a.LJIIJ.setOnCloseListener(new ACListenerS56S0100000_19(this, 39));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.a.LJIIJ);
        C796440V5z c796440V5z6 = this.a;
        c796440V5z6.getClass();
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", c796440V5z6.LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("overseas_user_verify_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.service.interceptor.NonMainlandInterceptor", "com.ss.android.ugc.aweme.account.service.interceptor.NonMainlandInterceptor", "onOverseasUserVerifyShow", "()V", "0");
    }

    public RunnableC795790V3m(C796440V5z c796440V5z) {
        this.a = c796440V5z;
    }
}
