package X;

import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0wmi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1798170wmi implements InterfaceC487020Iwb {
    public final /* synthetic */ AbsDialog LIZ;
    public final /* synthetic */ byte LIZIZ;
    public final /* synthetic */ InterfaceC1797940wmL LIZJ;
    public final /* synthetic */ C0JJ3 LIZLLL;
    public final /* synthetic */ C1798260wmr LJ;

    @Override // X.InterfaceC487020Iwb
    public final void onLoginWhenBackground() {
        AppBrandLogger.e("Anti-DD_Login", "onLoginWhenBackground");
    }

    @Override // X.InterfaceC487020Iwb
    public final void onLoginUnSupport() {
        AppBrandLogger.e("Anti-DD_Login", "onLoginUnSupport");
        C0J9U.LIZLLL(new Runnable() { // from class: X.0wmj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.dismissAllowingStateLoss();
                ((BasicUiService) this.a.LJ.LIZ.LJIIJ.getService(BasicUiService.class)).showToast(ResUtils.getString(R.string.__res_0x7f1158a0), 0L);
            }
        }, true);
        C0J9U.LIZJ(new Runnable() { // from class: X.0wmn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1797990wmQ c1797990wmQ = this.a.LJ.LIZ;
                c1797990wmQ.LJIIL.exitMiniGame(c1797990wmQ.LJIIJJI.getCurrentActivity());
            }
        }, 2000L);
        ((HealthUtil) this.LJ.LIZ.LJIIJ.getService(HealthUtil.class)).m("mp_anti_addiction_exception", -3, C0JJ4.LIZ(this.LIZLLL).LIZ());
    }

    @Override // X.InterfaceC487020Iwb
    public final void onLoginFail(String str) {
        AppBrandLogger.e("Anti-DD_Login", "onLoginFail");
    }

    @Override // X.InterfaceC487020Iwb
    public final void onTriggerHostClientLogin(String str) {
        AppBrandLogger.i("Anti-DD_Login", "onTriggerHostClientLogin");
    }

    @Override // X.InterfaceC487020Iwb
    public final void onLoginSuccess(BdpUserInfo bdpUserInfo) {
        AppBrandLogger.i("Anti-DD_Login", "onLoginSuccess");
        C0J9U.LIZLLL(new Runnable() { // from class: X.0wmh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.dismissAllowingStateLoss();
                C1798170wmi c1798170wmi = this.a;
                C1797990wmQ c1797990wmQ = c1798170wmi.LJ.LIZ;
                c1797990wmQ.LIZIZ.LIZ(c1798170wmi.LIZIZ, c1798170wmi.LIZJ, 5, null);
                this.a.LJ.LIZ.LIZ.LIZIZ = true;
            }
        }, true);
    }

    public C1798170wmi(C1798260wmr c1798260wmr, AbsDialog absDialog, byte b, InterfaceC1797940wmL interfaceC1797940wmL, C0JJ3 c0jj3) {
        this.LJ = c1798260wmr;
        this.LIZ = absDialog;
        this.LIZIZ = b;
        this.LIZJ = interfaceC1797940wmL;
        this.LIZLLL = c0jj3;
    }
}
