package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;

/* renamed from: X.0wm0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1797730wm0 implements InterfaceC1797370wlQ {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ FragmentActivity LIZJ;
    public final /* synthetic */ CharSequence LIZLLL;
    public final /* synthetic */ byte LJ;
    public final /* synthetic */ InterfaceC1797940wmL LJFF;
    public final /* synthetic */ C1797700wlx LJI;

    @Override // X.InterfaceC1797370wlQ
    public final void LIZ(AbsDialog absDialog) {
        if (!"payment".equals(this.LIZ) && !"api".equals(this.LIZ)) {
            this.LJI.LIZ.LJFF.LIZ(absDialog, !TextUtils.isEmpty(this.LIZIZ), this.LIZ, new InterfaceC1797370wlQ() { // from class: X.0wlz
                @Override // X.InterfaceC1797370wlQ
                public final void LIZ(AbsDialog absDialog2) {
                    if ("duration".equals(this.LIZ.LIZ) || "after_auth".equals(this.LIZ.LIZ) || "after_cancel_auth".equals(this.LIZ.LIZ)) {
                        if (this.LIZ.LJI.LIZJ().LIZIZ() || 3 == this.LIZ.LJI.LIZJ().LIZ || C1797640wlr.LIZ(this.LIZ.LJI.LIZJ().LIZ)) {
                            C1797990wmQ c1797990wmQ = this.LIZ.LJI.LIZ;
                            c1797990wmQ.LJIIL.exitMiniGame(c1797990wmQ.LJIIJJI.getCurrentActivity());
                        }
                    }
                }
            }, new InterfaceC1797370wlQ() { // from class: X.0wm1
                @Override // X.InterfaceC1797370wlQ
                public final void LIZ(AbsDialog absDialog2) {
                    C1797730wm0 c1797730wm0 = this.LIZ;
                    c1797730wm0.LJI.LJFF(c1797730wm0.LIZJ, c1797730wm0.LIZIZ, c1797730wm0.LIZLLL, c1797730wm0.LIZ, c1797730wm0.LJ, c1797730wm0.LJFF);
                }
            });
            return;
        }
        if (absDialog != null) {
            absDialog.dismissAllowingStateLoss();
        }
    }

    public C1797730wm0(C1797700wlx c1797700wlx, String str, String str2, FragmentActivity fragmentActivity, CharSequence charSequence, byte b, InterfaceC1797940wmL interfaceC1797940wmL) {
        this.LJI = c1797700wlx;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = fragmentActivity;
        this.LIZLLL = charSequence;
        this.LJ = b;
        this.LJFF = interfaceC1797940wmL;
    }
}
