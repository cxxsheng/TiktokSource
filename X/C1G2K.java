package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GestureDetectorCompat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G2K, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G2K implements C0BIW {
    public final Function0<Boolean> LIZ;
    public final Function2<Float, Float, Boolean> LIZIZ;
    public final Function1<ScaleGestureDetector, Boolean> LIZJ;
    public final C1G2N LIZLLL;
    public final ScaleGestureDetector LJ;
    public final GestureDetectorCompat LJFF;

    @Override // X.C0BIW
    public void onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJ.onTouchEvent(event);
        this.LJFF.onTouchEvent(event);
    }

    public C1G2K(AppCompatActivity context, Function0 doubleTap, Function1 scale, Function2 singleTapConfirmed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(doubleTap, "doubleTap");
        Intrinsics.checkNotNullParameter(singleTapConfirmed, "singleTapConfirmed");
        Intrinsics.checkNotNullParameter(scale, "scale");
        this.LIZ = doubleTap;
        this.LIZIZ = singleTapConfirmed;
        this.LIZJ = scale;
        this.LIZLLL = new C1G2N(this);
        this.LJ = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: X.1G2M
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
                return this.a.LIZJ.invoke(detector).booleanValue();
            }
        });
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, new GestureDetector.SimpleOnGestureListener());
        gestureDetectorCompat.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: X.1G2L
            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return this.a.LIZLLL.LIZ.LIZ.invoke().booleanValue();
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return this.a.LIZLLL.LIZ.LIZIZ.invoke(Float.valueOf(e.getX()), Float.valueOf(e.getY())).booleanValue();
            }
        });
        this.LJFF = gestureDetectorCompat;
    }
}
