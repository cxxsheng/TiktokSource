package X;

import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wli, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1797550wli implements InterfaceC1798360wn1 {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ VerifyInputDialog LIZJ;

    public final void LIZ(int i, String str) {
        int i2;
        VerifyInputDialog verifyInputDialog = this.LIZJ;
        if (i < 0) {
            i2 = 6;
        } else {
            i2 = i;
        }
        verifyInputDialog.mVerifiedRespCode = Integer.valueOf(i2);
        if (this.LIZJ.invalidState(true)) {
            return;
        }
        this.LIZJ.setRBtnState(1);
        this.LIZJ.showToast(str);
        if (i == 50004) {
            C1797540wlh c1797540wlh = this.LIZJ.mToastManager;
            C0J9U.LIZJ(new Runnable() { // from class: X.0wll
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.LIZJ.invalidState(false)) {
                        return;
                    }
                    this.a.LIZJ.dismissAllowingStateLoss();
                }
            }, c1797540wlh.LIZJ.getDuration() + 2500 + c1797540wlh.LIZLLL.getDuration());
        }
    }

    public C1797550wli(VerifyInputDialog verifyInputDialog, String str, String str2) {
        this.LIZJ = verifyInputDialog;
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
