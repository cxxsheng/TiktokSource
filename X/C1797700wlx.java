package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.health.ui.dialog.AbsCloseBtnDialog;
import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog;
import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyResultDialog;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0wlx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797700wlx extends AbstractC1797810wm8 {
    public AbsCloseBtnDialog LIZIZ;
    public C1797640wlr LIZJ;
    public C1797570wlk LIZLLL;

    public final C1797570wlk LIZIZ() {
        if (this.LIZLLL == null) {
            this.LIZLLL = new C1797570wlk();
        }
        return this.LIZLLL;
    }

    public final C1797640wlr LIZJ() {
        if (this.LIZJ == null) {
            this.LIZJ = new C1797640wlr();
        }
        return this.LIZJ;
    }

    public C1797700wlx(C1797990wmQ c1797990wmQ) {
        super(c1797990wmQ);
    }

    public final void LIZ(byte b, InterfaceC1797940wmL interfaceC1797940wmL, int i, JSONObject jSONObject) {
        try {
            HealthUtil.tryCallback(interfaceC1797940wmL, i, jSONObject);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.hea.ui.del.ant12", "fin2cer4", "java/lang/Throwable", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("AntiInputDelegate", "verifyOver runOnDismiss EXP", th);
                if (!this.LIZ.LJIIL.sGameExited) {
                    C1797990wmQ c1797990wmQ = this.LIZ;
                }
            } finally {
                C1797990wmQ c1797990wmQ2 = this.LIZ;
                if (!c1797990wmQ2.LJIIL.sGameExited) {
                    c1797990wmQ2.LJIIJJI.removeDialogFlag(b);
                }
            }
        }
    }

    public final AbsCloseBtnDialog LJFF(FragmentActivity fragmentActivity, String str, CharSequence charSequence, String str2, byte b, InterfaceC1797940wmL interfaceC1797940wmL) {
        byte b2 = 0;
        if (3 != LIZJ().LIZ) {
            b2 = 4;
        }
        VerifyInputDialog verifyInputDialogNewInst = VerifyInputDialog.newInst(this.LIZ.LJIIJ, str, charSequence, str2, b2, LIZJ().LIZ);
        this.LIZIZ = verifyInputDialogNewInst;
        Objects.requireNonNull(verifyInputDialogNewInst);
        verifyInputDialogNewInst.runOnDismiss((InterfaceC1797360wlP) new C1797780wm5(this, verifyInputDialogNewInst, fragmentActivity, str, charSequence, str2, b, interfaceC1797940wmL));
        verifyInputDialogNewInst.clickLeft(new C1797730wm0(this, str2, str, fragmentActivity, charSequence, b, interfaceC1797940wmL));
        verifyInputDialogNewInst.setInfoCallback(new C1797650wls(this));
        BdpPopupService bdpPopupService = (BdpPopupService) this.LIZ.LJIIJ.getService(BdpPopupService.class);
        InterfaceC1797330wlM.LLLZZ.getClass();
        bdpPopupService.submit(new C1797490wlc(verifyInputDialogNewInst, fragmentActivity, verifyInputDialogNewInst, fragmentActivity, str2));
        this.LIZ.LJIIL.mpCertFillShow(str2);
        return this.LIZIZ;
    }

    public final AbsCloseBtnDialog LIZLLL(final FragmentActivity fragmentActivity, String str, CharSequence charSequence, String str2, byte b, InterfaceC1797940wmL interfaceC1797940wmL, int i) {
        boolean z;
        String str3;
        if (i != 2) {
            if (i != 3) {
                if (i != 4 && i != 5) {
                    if (i == 1 || i == 2 || i == 3) {
                    }
                    return this.LIZIZ;
                }
                BdpAppContext bdpAppContext = this.LIZ.LJIIJ;
                if (4 == LIZJ().LIZ) {
                    z = true;
                } else {
                    z = false;
                }
                int i2 = C482310Ip0.LIZIZ;
                if (z) {
                    str3 = "success";
                } else {
                    str3 = "fail";
                }
                C473260IaP c473260IaP = new C473260IaP("mp_guard_com_show", bdpAppContext, null, null);
                c473260IaP.LIZ.kv("start_type", str2);
                c473260IaP.LIZ.kv("cert_result_type", str3);
                c473260IaP.LIZ();
                if (i == 4 || i == 5) {
                    BdpAppContext bdpAppContext2 = this.LIZ.LJIIJ;
                    int i3 = LIZJ().LIZ;
                    C1797570wlk c1797570wlkLIZIZ = LIZIZ();
                    final VerifyResultDialog verifyResultDialogNewInst = VerifyResultDialog.newInst(bdpAppContext2, str, charSequence, str2, (byte) 0, i3, ResUtils.getString(R.string.__res_0x7f11580a, c1797570wlkLIZIZ.LIZ, c1797570wlkLIZIZ.LIZIZ, c1797570wlkLIZIZ.LIZJ));
                    this.LIZIZ = verifyResultDialogNewInst;
                    Objects.requireNonNull(verifyResultDialogNewInst);
                    verifyResultDialogNewInst.runOnDismiss((InterfaceC1797360wlP) new C1797760wm3(this, verifyResultDialogNewInst, fragmentActivity, str, charSequence, str2, b, interfaceC1797940wmL));
                    BdpPopupService bdpPopupService = (BdpPopupService) this.LIZ.LJIIJ.getService(BdpPopupService.class);
                    InterfaceC1797330wlM.LLLZZ.getClass();
                    bdpPopupService.submit(new C1797280wlH(verifyResultDialogNewInst, fragmentActivity) { // from class: X.0wlW
                        @Override // X.C1797280wlH, X.InterfaceC1797330wlM
                        public final void onHide() {
                            verifyResultDialogNewInst.fadeOut();
                        }

                        @Override // X.C1797280wlH
                        public final void onDialogShow(boolean z2) {
                            if (z2) {
                                verifyResultDialogNewInst.show(fragmentActivity);
                            } else {
                                verifyResultDialogNewInst.fadeIn();
                            }
                        }

                        {
                            int i4 = C0JJS.LJ;
                        }
                    });
                    this.LIZ.LJIIL.mpCertFillShow(str2);
                    this.LIZIZ = this.LIZIZ;
                }
                return this.LIZIZ;
            }
            BdpAppContext bdpAppContext3 = this.LIZ.LJIIJ;
            int i4 = C482310Ip0.LIZIZ;
            C473260IaP c473260IaP2 = new C473260IaP("mp_guard_id_show", bdpAppContext3, null, null);
            c473260IaP2.LIZ.kv("start_type", str2);
            c473260IaP2.LIZ();
        } else {
            BdpAppContext bdpAppContext4 = this.LIZ.LJIIJ;
            int i5 = C482310Ip0.LIZIZ;
            C473260IaP c473260IaP3 = new C473260IaP("mp_guard_fill_show", bdpAppContext4, null, null);
            c473260IaP3.LIZ.kv("start_type", str2);
            c473260IaP3.LIZ();
        }
        this.LIZIZ = LJFF(fragmentActivity, str, charSequence, str2, b, interfaceC1797940wmL);
        return this.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(androidx.fragment.app.FragmentActivity r8, java.lang.String r9, java.lang.CharSequence r10, java.lang.String r11, byte r12, X.InterfaceC1797940wmL r13, java.lang.Integer r14, org.json.JSONObject r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1797700wlx.LJ(androidx.fragment.app.FragmentActivity, java.lang.String, java.lang.CharSequence, java.lang.String, byte, X.0wmL, java.lang.Integer, org.json.JSONObject):void");
    }
}
