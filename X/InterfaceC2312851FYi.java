package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

/* renamed from: X.1FYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public interface InterfaceC2312851FYi {
    boolean onDoubleClick(MotionEvent motionEvent);

    boolean onDown(MotionEvent motionEvent);

    boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

    boolean onMove(C1FYK c1fyk);

    boolean onMoveBegin(C1FYK c1fyk, float f, float f2);

    void onMoveEnd(C1FYK c1fyk);

    void onMultiPointerDown(MotionEvent motionEvent, int[] iArr);

    void onMultiPointerMove(MotionEvent motionEvent, int[] iArr);

    void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr);

    void onMultiPointerSingleTapUp(MotionEvent motionEvent, int[] iArr);

    void onMultiPointerUp(MotionEvent motionEvent, int[] iArr);

    boolean onPointerDown();

    boolean onPointerUp();

    boolean onRotation(float f);

    boolean onRotationBegin(C1FYP c1fyp);

    boolean onRotationEnd(float f);

    boolean onScale(ScaleGestureDetector scaleGestureDetector);

    boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector);

    boolean onScaleEnd(float f);

    boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

    boolean onSingleTapConfirmed(MotionEvent motionEvent);

    boolean onSingleTapUp(MotionEvent motionEvent);

    void onTouchEvent(MotionEvent motionEvent);

    boolean onUp(MotionEvent motionEvent);
}
