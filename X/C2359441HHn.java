package X;

import Y.ARunnableS182S0200000_51;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2359441HHn extends GestureDetector.SimpleOnGestureListener {
    public final ZoomableControllerImp a;
    public final PointF b;
    public C1HI0 c;
    public boolean d;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        throw null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLongPress(e);
    }

    public C2359441HHn(ZoomableControllerImp zoomableControllerImp) {
        Intrinsics.checkNotNullParameter(zoomableControllerImp, "zoomableControllerImp");
        this.a = zoomableControllerImp;
        this.b = new PointF();
        this.d = true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent e) {
        C1HI0 c1hi0;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.d || (c1hi0 = this.c) == null) {
            return false;
        }
        ZoomableControllerImp zoomableControllerImp = this.a;
        PointF pointF = new PointF(e.getX(), e.getY());
        int actionMasked = e.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                zoomableControllerImp.LJII.getValues(zoomableControllerImp.LJIIIZ);
                float fNextFactor = c1hi0.nextFactor(zoomableControllerImp.LJIIIZ[0]);
                if (zoomableControllerImp.LJIILLIIL.isRunning()) {
                    zoomableControllerImp.LJIIJ();
                }
                zoomableControllerImp.LJIJJLI = true;
                ARunnableS182S0200000_51 aRunnableS182S0200000_51 = new ARunnableS182S0200000_51(zoomableControllerImp, 2);
                zoomableControllerImp.LJIILIIL.reset();
                Matrix matrix = zoomableControllerImp.LJIILIIL;
                float[] fArr = zoomableControllerImp.LJIIIZ;
                fArr[0] = pointF.x;
                fArr[1] = pointF.y;
                zoomableControllerImp.LJII.invert(zoomableControllerImp.LJIIIIZZ);
                zoomableControllerImp.LJIIIIZZ.mapPoints(fArr, 0, fArr, 0, 1);
                PointF pointF2 = new PointF(fArr[0], fArr[1]);
                matrix.setScale(fNextFactor, fNextFactor, pointF2.x, pointF2.y);
                float f = pointF2.x;
                float f2 = pointF2.y;
                matrix.getValues(zoomableControllerImp.LJIIIZ);
                float f3 = zoomableControllerImp.LJIIIZ[0];
                float fMin = Math.min(Math.max(1.0f, f3), zoomableControllerImp.LIZLLL);
                if (fMin != f3) {
                    float f4 = fMin / f3;
                    matrix.postScale(f4, f4, f, f2);
                }
                zoomableControllerImp.LJFF(matrix);
                zoomableControllerImp.LJIIIZ(zoomableControllerImp.LJIILIIL, zoomableControllerImp.LJIIZILJ, aRunnableS182S0200000_51, null);
            }
            return true;
        }
        this.b.set(pointF);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        ZoomableControllerImp zoomableControllerImp = this.a;
        zoomableControllerImp.LJII.getValues(zoomableControllerImp.LJIIIZ);
        if (zoomableControllerImp.LJIIIZ[0] > 1.0f) {
            int i = (int) f;
            int i2 = (int) f2;
            if (!zoomableControllerImp.LJIILLIIL.isRunning()) {
                if (zoomableControllerImp.LJIJI.computeScrollOffset() && zoomableControllerImp.LJIJI.computeScrollOffset()) {
                    zoomableControllerImp.LJIJI.forceFinished(true);
                }
                zoomableControllerImp.LJIJI.fling(0, 0, i, i2, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
                zoomableControllerImp.LJIILL.set(zoomableControllerImp.LJII);
                Matrix matrix = zoomableControllerImp.LJII;
                matrix.set(matrix);
                zoomableControllerImp.LIZIZ();
            }
        }
        return false;
    }
}
