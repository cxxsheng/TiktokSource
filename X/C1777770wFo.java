package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;

/* renamed from: X.0wFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777770wFo {
    public final ScaleGestureDetector LIZ;
    public final GestureDetector LIZIZ;
    public final GestureDetectorOnGestureListenerC1777750wFm LIZJ;
    public MotionEvent LIZLLL;

    public final boolean LIZ(MotionEvent motionEvent) {
        motionEvent.getActionMasked();
        boolean zOnTouchEvent = this.LIZIZ.onTouchEvent(motionEvent);
        this.LIZLLL = MotionEvent.obtain(motionEvent);
        this.LIZ.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            this.LIZJ.getClass();
        }
        if (motionEvent.getActionMasked() == 6) {
            GestureDetectorOnGestureListenerC1777750wFm gestureDetectorOnGestureListenerC1777750wFm = this.LIZJ;
            motionEvent.getPointerId(0);
            gestureDetectorOnGestureListenerC1777750wFm.getClass();
        }
        return zOnTouchEvent;
    }

    public C1777770wFo(Context context, GestureDetectorOnGestureListenerC1777750wFm gestureDetectorOnGestureListenerC1777750wFm) {
        GestureDetector.OnGestureListener onGestureListener = new GestureDetector.OnGestureListener() { // from class: X.0wFp
            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                this.a.LIZJ.getClass();
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent motionEvent) {
                this.a.LIZJ.getClass();
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return this.a.LIZJ.onDown(motionEvent);
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                return this.a.LIZJ.onSingleTapUp(motionEvent);
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                this.a.LIZJ.getClass();
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return this.a.LIZJ.onScroll(motionEvent, motionEvent2, f, f2);
            }
        };
        ScaleGestureDetector.OnScaleGestureListener onScaleGestureListener = new ScaleGestureDetector.OnScaleGestureListener() { // from class: X.0wFn
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
                this.a.LIZJ.onScaleEnd(scaleGestureDetector);
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                return this.a.LIZJ.onScale(scaleGestureDetector);
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                MotionEvent motionEvent = this.a.LIZLLL;
                if (motionEvent != null && motionEvent.getPointerCount() <= 1) {
                    return false;
                }
                return this.a.LIZJ.onScaleBegin(scaleGestureDetector);
            }
        };
        this.LIZLLL = null;
        this.LIZJ = gestureDetectorOnGestureListenerC1777750wFm;
        GestureDetector gestureDetector = new GestureDetector(context, onGestureListener);
        this.LIZIZ = gestureDetector;
        gestureDetector.setOnDoubleTapListener(gestureDetectorOnGestureListenerC1777750wFm);
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, onScaleGestureListener);
        this.LIZ = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        try {
            Field declaredField = ScaleGestureDetector.class.getDeclaredField("mMinSpan");
            declaredField.setAccessible(true);
            declaredField.set(scaleGestureDetector, 1);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
