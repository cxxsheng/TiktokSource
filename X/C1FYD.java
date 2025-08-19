package X;

import android.view.MotionEvent;

/* renamed from: X.1FYD, reason: invalid class name */
/* loaded from: classes47.dex */
public interface C1FYD {
    boolean LIZ(C1FYA c1fya);

    void LIZIZ(C1FYA c1fya);

    boolean LIZJ(C1FYA c1fya);

    void onDoubleTap(MotionEvent motionEvent);

    boolean onDown(MotionEvent motionEvent);

    void onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

    void onLongPress(MotionEvent motionEvent);

    void onMoveEnd(C1FYK c1fyk);

    boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

    void onSingleTapConfirmed(MotionEvent motionEvent);
}
