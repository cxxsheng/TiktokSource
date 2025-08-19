package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.0lSD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362620lSD extends C1362470lRy {
    public final Context LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;
    public int LJJI;

    @Override // X.C1362470lRy
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C1362470lRy
    public final float LJII() {
        return 17.0f;
    }

    @Override // X.C1362470lRy
    public final float LJIIIIZZ() {
        return 24.0f;
    }

    @Override // X.C1362470lRy
    public final int LIZ() {
        return this.LJJI;
    }

    @Override // X.C1362470lRy
    public final int LIZJ() {
        return this.LJIJJLI;
    }

    @Override // X.C1362470lRy
    public final int LIZLLL() {
        return this.LJIJ;
    }

    @Override // X.C1362470lRy
    public final int LJ() {
        return this.LJIL;
    }

    @Override // X.C1362470lRy
    public final int LJFF() {
        return this.LJIILLIIL;
    }

    @Override // X.C1362470lRy
    public final int LJI() {
        return this.LJIIZILJ;
    }

    @Override // X.C1362470lRy
    public final int LJIIIZ() {
        return this.LJJ;
    }

    @Override // X.C1362470lRy
    public final int LJIIJ() {
        return this.LJIJJ;
    }

    public final double LJIIJJI() {
        return (LJIIL() * 184) / 433;
    }

    public final double LJIILIIL() {
        return UIUtils.getStatusBarHeight(this.LJIILL) + (UIUtils.getScreenHeight(this.LJIILL) * 0.057d) + UIUtils.dip2Px(this.LJIILL, 44.0f);
    }

    public final double LJIIL() {
        return (UIUtils.getScreenHeight(this.LJIILL) - (UIUtils.dip2Px(this.LJIILL, 145.0f) + (UIUtils.getScreenHeight(this.LJIILL) * 0.057d))) - LJIILIIL();
    }

    public final void LJIILJJIL() {
        this.LJIJI = (int) LJIILIIL();
        this.LJIJJ = UIUtils.getScreenWidth(this.LJIILL);
        this.LJIJJLI = (int) LJIIL();
        this.LJIL = (int) LJIIJJI();
        this.LJJ = (int) LJIIJJI();
        this.LJJI = (int) ((LJIIL() - this.LJIL) - this.LJIJ);
    }

    public C1362620lSD() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        this.LJIILL = applicationContext;
        this.LJIILLIIL = (int) UIUtils.dip2Px(applicationContext, 60.0f);
        this.LJIIZILJ = (int) UIUtils.dip2Px(applicationContext, 10.0f);
        int iDip2Px = (int) UIUtils.dip2Px(applicationContext, 28.0f);
        this.LJIJ = iDip2Px;
        this.LJIJI = (int) LJIILIIL();
        this.LJIJJ = UIUtils.getScreenWidth(applicationContext);
        this.LJIJJLI = (int) LJIIL();
        this.LJIL = (int) LJIIJJI();
        this.LJJ = (int) LJIIJJI();
        this.LJJI = (int) ((LJIIL() - this.LJIL) - iDip2Px);
    }
}
