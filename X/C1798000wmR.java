package X;

import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.minigame.merge.miniapp.game.health.ui.dialog.PromptDialog;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;

/* renamed from: X.0wmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1798000wmR implements InterfaceC1797370wlQ {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ InterfaceC1797940wmL LIZJ;
    public final /* synthetic */ boolean LIZLLL;
    public final /* synthetic */ PromptDialog LJ;
    public final /* synthetic */ InterfaceC1797370wlQ LJFF;
    public final /* synthetic */ C1798070wmY LJI;

    @Override // X.InterfaceC1797370wlQ
    public final void LIZ(AbsDialog absDialog) {
        C1797990wmQ c1797990wmQ = this.LJI.LIZ;
        c1797990wmQ.LJFF.LIZ(absDialog, this.LIZ, this.LIZIZ, new InterfaceC1797370wlQ() { // from class: X.0wmS
            @Override // X.InterfaceC1797370wlQ
            public final void LIZ(AbsDialog absDialog2) {
                HealthUtil.tryCallback(this.LIZ.LIZJ, 2);
                C1798000wmR c1798000wmR = this.LIZ;
                if (!c1798000wmR.LIZLLL) {
                    C1797990wmQ c1797990wmQ2 = c1798000wmR.LJI.LIZ;
                    c1797990wmQ2.LJIIL.exitMiniGame(c1797990wmQ2.LJIIJJI.getCurrentActivity());
                }
                this.LIZ.LJ.dismissAllowingStateLoss();
            }
        }, new InterfaceC1797370wlQ() { // from class: X.0wmU
            @Override // X.InterfaceC1797370wlQ
            public final void LIZ(AbsDialog absDialog2) {
                C1798000wmR c1798000wmR = this.LIZ;
                if (!c1798000wmR.LIZ) {
                    c1798000wmR.LJ.fadeIn();
                }
                C1798000wmR c1798000wmR2 = this.LIZ;
                c1798000wmR2.LJFF.LIZ(c1798000wmR2.LJ);
            }
        });
    }

    public C1798000wmR(C1798070wmY c1798070wmY, boolean z, String str, InterfaceC1797940wmL interfaceC1797940wmL, boolean z2, PromptDialog promptDialog, C1797960wmN c1797960wmN) {
        this.LJI = c1798070wmY;
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = interfaceC1797940wmL;
        this.LIZLLL = z2;
        this.LJ = promptDialog;
        this.LJFF = c1797960wmN;
    }
}
