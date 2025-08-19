package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

/* renamed from: X.1FYZ, reason: invalid class name */
/* loaded from: classes47.dex */
public interface C1FYZ {
    boolean LIZJ(MotionEvent motionEvent, View view);

    boolean onDoubleClick(MotionEvent motionEvent);

    boolean onDown(MotionEvent motionEvent);

    boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

    boolean onMove(C1FYK c1fyk);

    boolean onMoveBegin(C1FYK c1fyk, float f, float f2);

    void onMoveEnd(C1FYK c1fyk);

    void onMultiPointerDown(MotionEvent motionEvent, int[] iArr);

    void onMultiPointerMove(MotionEvent motionEvent, int[] iArr);

    void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr);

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

    boolean onTouchEvent(MotionEvent motionEvent);

    boolean onUp(MotionEvent motionEvent);

    C0RCS scene();
}
