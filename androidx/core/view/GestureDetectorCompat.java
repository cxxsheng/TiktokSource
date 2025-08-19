package androidx.core.view;

import X.C1780750wKc;
import X.InterfaceC1780760wKd;
import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* loaded from: classes30.dex */
public final class GestureDetectorCompat {
    public final InterfaceC1780760wKd mImpl;

    public boolean isLongpressEnabled() {
        return this.mImpl.LIZ();
    }

    public void setIsLongpressEnabled(boolean z) {
        this.mImpl.LIZIZ(z);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.mImpl.LIZJ(onDoubleTapListener);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return ((C1780750wKc) this.mImpl).LIZ.onTouchEvent(motionEvent);
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.mImpl = new C1780750wKc(context, onGestureListener, handler);
    }
}
