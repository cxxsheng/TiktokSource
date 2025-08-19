package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp;

/* renamed from: X.1HHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2359461HHp implements InterfaceC2359521HHv<C2359451HHo> {
    public final C2359451HHo LIZ;
    public C1HI2 LIZIZ;
    public boolean LIZJ;
    public float LIZLLL;
    public final RectF LJ = new RectF();
    public final RectF LJFF = new RectF();
    public final RectF LJI = new RectF();
    public final Matrix LJII = new Matrix();
    public final Matrix LJIIIIZZ = new Matrix();
    public final float[] LJIIIZ = new float[9];

    @Override // X.InterfaceC2359521HHv
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public void onGestureEnd(C2359451HHo c2359451HHo) {
    }

    public final void LIZIZ() {
        this.LJII.mapRect(this.LJI, this.LJFF);
        C1HI2 c1hi2 = this.LIZIZ;
        if (c1hi2 != null && this.LIZJ) {
            c1hi2.LIZ();
        }
    }

    public final void LIZLLL() {
        RectF rectF = this.LJ;
        RectF rectF2 = this.LJFF;
        if (rectF2.width() <= rectF.width() && rectF2.height() <= rectF.height()) {
            this.LIZLLL = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        } else {
            this.LIZLLL = Math.max(rectF2.width() / rectF.width(), rectF2.height() / rectF.height());
        }
    }

    public AbstractC2359461HHp(C2359451HHo c2359451HHo) {
        this.LIZ = c2359451HHo;
        c2359451HHo.LIZ.add(this);
    }

    public final void LIZJ(boolean z) {
        this.LIZJ = z;
        if (!z) {
            ZoomableControllerImp zoomableControllerImp = (ZoomableControllerImp) this;
            zoomableControllerImp.LJIIJ();
            if (zoomableControllerImp.LJIJI.computeScrollOffset()) {
                zoomableControllerImp.LJIJI.forceFinished(true);
            }
            zoomableControllerImp.LJIILJJIL.reset();
            zoomableControllerImp.LJIILIIL.reset();
            zoomableControllerImp.LJII.reset();
            zoomableControllerImp.LIZIZ();
        }
    }
}
