package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

/* renamed from: X.0RiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC707580RiT implements C1FYZ {
    @Override // X.C1FYZ
    public boolean LIZJ(MotionEvent motionEvent, View view) {
        return false;
    }

    @Override // X.C1FYZ
    public boolean onDoubleClick(MotionEvent motionEvent) {
        return this instanceof C688190QsI;
    }

    @Override // X.C1FYZ
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // X.C1FYZ
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return this instanceof C706210RgG;
    }

    @Override // X.C1FYZ
    public boolean onMove(C1FYK c1fyk) {
        return false;
    }

    @Override // X.C1FYZ
    public boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
        return false;
    }

    @Override // X.C1FYZ
    public void onMoveEnd(C1FYK c1fyk) {
    }

    @Override // X.C1FYZ
    public boolean onPointerDown() {
        return false;
    }

    @Override // X.C1FYZ
    public boolean onPointerUp() {
        return false;
    }

    @Override // X.C1FYZ
    public boolean onRotation(float f) {
        return false;
    }

    @Override // X.C1FYZ
    public boolean onRotationBegin(C1FYP c1fyp) {
        return this instanceof C706210RgG;
    }

    @Override // X.C1FYZ
    public boolean onRotationEnd(float f) {
        return false;
    }

    @Override // X.C1FYZ
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        return false;
    }

    @Override // X.C1FYZ
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return this instanceof C706210RgG;
    }

    @Override // X.C1FYZ
    public boolean onScaleEnd(float f) {
        return false;
    }

    @Override // X.C1FYZ
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // X.C1FYZ
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return this instanceof C688190QsI;
    }

    @Override // X.C1FYZ
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // X.C1FYZ
    public boolean onUp(MotionEvent motionEvent) {
        return false;
    }
}
