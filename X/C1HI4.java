package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.photodraweeview.gestures.DefaultGestureHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HI4, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HI4 extends GestureDetector.SimpleOnGestureListener {
    public GestureDetector.SimpleOnGestureListener a;
    public final DefaultGestureHandler b;

    public C1HI4(DefaultGestureHandler defaultGestureHandler) {
        Intrinsics.checkNotNullParameter(defaultGestureHandler, "defaultGestureHandler");
        this.b = defaultGestureHandler;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.a;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onDoubleTap(e);
        }
        return this.b.onDoubleTap(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.a;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onDoubleTapEvent(e);
        }
        return this.b.onDoubleTapEvent(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.a;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onDown(e);
        }
        return this.b.onDown(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.a;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onLongPress(e);
        }
        this.b.onLongPress(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.a;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onShowPress(e);
        }
        this.b.onShowPress(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.a;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onSingleTapConfirmed(e);
        }
        return this.b.onSingleTapConfirmed(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.a;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onSingleTapUp(e);
        }
        return this.b.onSingleTapUp(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.a;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onFling(e1, e2, f, f2);
        }
        return this.b.onFling(e1, e2, f, f2);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = this.a;
        if (simpleOnGestureListener != null) {
            simpleOnGestureListener.onScroll(e1, e2, f, f2);
        }
        return this.b.onScroll(e1, e2, f, f2);
    }
}
