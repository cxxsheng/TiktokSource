package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

/* renamed from: X.0ShZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC732500ShZ extends InterfaceC2312851FYi {
    View getContentView();

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onDoubleClick(MotionEvent motionEvent);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onDown(MotionEvent motionEvent);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onMove(C1FYK c1fyk);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onMoveBegin(C1FYK c1fyk, float f, float f2);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ void onMoveEnd(C1FYK c1fyk);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ void onMultiPointerDown(MotionEvent motionEvent, int[] iArr);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ void onMultiPointerMove(MotionEvent motionEvent, int[] iArr);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ void onMultiPointerSingleTapUp(MotionEvent motionEvent, int[] iArr);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ void onMultiPointerUp(MotionEvent motionEvent, int[] iArr);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onPointerDown();

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onPointerUp();

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onRotation(float f);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onRotationBegin(C1FYP c1fyp);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onRotationEnd(float f);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onScale(ScaleGestureDetector scaleGestureDetector);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onScaleEnd(float f);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onSingleTapConfirmed(MotionEvent motionEvent);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onSingleTapUp(MotionEvent motionEvent);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ void onTouchEvent(MotionEvent motionEvent);

    @Override // X.InterfaceC2312851FYi
    /* synthetic */ boolean onUp(MotionEvent motionEvent);
}
