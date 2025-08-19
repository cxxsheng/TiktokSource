package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773920w9b extends C1773900w9Z implements InterfaceC1773940w9d {
    public final Context LIZ;
    public final InterfaceC1765840vwZ LIZIZ;
    public final View LIZJ;
    public Function2<? super Float, ? super Float, Unit> LIZLLL;
    public final ScaleGestureDetector LJ;
    public final GestureDetectorCompat LJFF;

    @Override // X.InterfaceC1773940w9d
    public void onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJ.onTouchEvent(event);
        this.LJFF.onTouchEvent(event);
    }

    public C1773920w9b(Context context, InterfaceC1765840vwZ cameraController, C1773870w9W previewView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        this.LIZ = context;
        this.LIZIZ = cameraController;
        this.LIZJ = previewView;
        this.LJ = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: X.0w9c
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                return this.a.LIZIZ.scaleCamera(detector.getCurrentSpan() - detector.getPreviousSpan(), detector.getScaleFactor());
            }
        });
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, new GestureDetector.SimpleOnGestureListener());
        gestureDetectorCompat.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: X.0w9a
            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.getClass();
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Function2<? super Float, ? super Float, Unit> function2;
                Intrinsics.checkNotNullParameter(e, "e");
                C1773920w9b c1773920w9b = this.a;
                float x = e.getX();
                float y = e.getY();
                if (c1773920w9b.LIZIZ.LJII(c1773920w9b.LIZJ.getWidth(), c1773920w9b.LIZ.getResources().getDisplayMetrics().density, new float[]{x, y}, c1773920w9b.LIZJ.getHeight()) && (function2 = c1773920w9b.LIZLLL) != null) {
                    function2.invoke(Float.valueOf(x), Float.valueOf(y));
                }
                return true;
            }
        });
        this.LJFF = gestureDetectorCompat;
    }
}
