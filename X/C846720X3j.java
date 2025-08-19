package X;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.live.photoviewer.ZoomableControllerImp;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0X3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C846720X3j extends GestureDetector.SimpleOnGestureListener {
    public final PointF a = new PointF();
    public final ZoomableControllerImp b;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        super.onLongPress(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return super.onSingleTapConfirmed(motionEvent);
    }

    public C846720X3j(ZoomableControllerImp zoomableControllerImp) {
        this.b = zoomableControllerImp;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        final ZoomableControllerImp zoomableControllerImp = this.b;
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                if (zoomableControllerImp.f7893t == null) {
                    zoomableControllerImp.f7893t = new C846820X3t(zoomableControllerImp);
                }
                InterfaceC846860X3x interfaceC846860X3x = zoomableControllerImp.f7893t;
                zoomableControllerImp.k.getValues(zoomableControllerImp.f2417m);
                float[] fArr = zoomableControllerImp.f2417m;
                float f = 2;
                zoomableControllerImp.A = true;
                zoomableControllerImp.k.getValues(fArr);
                float f2 = zoomableControllerImp.f2417m[0];
                ZoomableControllerImp zoomableControllerImp2 = ((C846820X3t) interfaceC846860X3x).LIZ;
                float f3 = zoomableControllerImp2.f;
                if (f3 == 0.0f) {
                    f3 = zoomableControllerImp2.g;
                }
                if (f2 >= (1.0f + f3) / f) {
                    f3 = 1.0f;
                }
                Runnable runnable = new Runnable() { // from class: X.0X3r
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        zoomableControllerImp.A = false;
                    }
                };
                if (zoomableControllerImp.v.isRunning()) {
                    zoomableControllerImp.LJIILL();
                }
                zoomableControllerImp.q.reset();
                Matrix matrix = zoomableControllerImp.q;
                float[] fArr2 = zoomableControllerImp.f2417m;
                fArr2[0] = pointF.x;
                fArr2[1] = pointF.y;
                zoomableControllerImp.k.invert(zoomableControllerImp.l);
                zoomableControllerImp.l.mapPoints(fArr2, 0, fArr2, 0, 1);
                PointF pointF2 = new PointF(fArr2[0], fArr2[1]);
                matrix.setScale(f3, f3, pointF2.x, pointF2.y);
                zoomableControllerImp.LJIIIIZZ(matrix, pointF2.x, pointF2.y);
                zoomableControllerImp.LJIIIZ(matrix);
                zoomableControllerImp.LJIILJJIL(zoomableControllerImp.q, zoomableControllerImp.w, runnable, null);
            }
            return true;
        }
        this.a.set(pointF);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ZoomableControllerImp zoomableControllerImp = this.b;
        zoomableControllerImp.k.getValues(zoomableControllerImp.f2417m);
        if (zoomableControllerImp.f2417m[0] > 1.0f) {
            int i = (int) f;
            int i2 = (int) f2;
            if (!zoomableControllerImp.v.isRunning() && zoomableControllerImp.e) {
                if (zoomableControllerImp.y.computeScrollOffset() && zoomableControllerImp.y.computeScrollOffset()) {
                    zoomableControllerImp.y.forceFinished(true);
                }
                zoomableControllerImp.y.fling(0, 0, i, i2, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
                zoomableControllerImp.s.set(zoomableControllerImp.k);
                Matrix matrix = zoomableControllerImp.k;
                matrix.set(matrix);
                zoomableControllerImp.LIZIZ();
            }
        }
        return false;
    }
}
