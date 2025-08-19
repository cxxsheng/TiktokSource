package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2312831FYg implements InterfaceC2312851FYi {
    public final InterfaceC2312851FYi a;

    @Override // X.InterfaceC2312851FYi
    public final boolean onPointerDown() {
        return this.a.onPointerDown();
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onPointerUp() {
        return this.a.onPointerUp();
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        return this.a.onRotation(f);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotationEnd(float f) {
        return this.a.onRotationEnd(f);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScaleEnd(float f) {
        return this.a.onScaleEnd(f);
    }

    public AbstractC2312831FYg(InterfaceC2312851FYi delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = delegate;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onDoubleClick(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return this.a.onDoubleClick(e);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onDown(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.a.onDown(event);
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onMove(C1FYK detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return this.a.onMove(detector);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMoveEnd(C1FYK detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.a.onMoveEnd(detector);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotationBegin(C1FYP detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return this.a.onRotationBegin(detector);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScale(ScaleGestureDetector scaleFactor) {
        Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
        return this.a.onScale(scaleFactor);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScaleBegin(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return this.a.onScaleBegin(detector);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return this.a.onSingleTapConfirmed(e);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return this.a.onSingleTapUp(e);
    }

    @Override // X.InterfaceC2312851FYi
    public void onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.onTouchEvent(event);
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onUp(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.a.onUp(event);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerDown(MotionEvent event, int[] iArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.onMultiPointerDown(event, iArr);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerMove(MotionEvent event, int[] iArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.onMultiPointerMove(event, iArr);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapDown(MotionEvent event, int[] iArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.onMultiPointerSingleTapDown(event, iArr);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapUp(MotionEvent event, int[] iArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.onMultiPointerSingleTapUp(event, iArr);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerUp(MotionEvent event, int[] iArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.onMultiPointerUp(event, iArr);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onMoveBegin(C1FYK detector, float f, float f2) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return this.a.onMoveBegin(detector, f, f2);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        return this.a.onFling(e1, e2, f, f2);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e1, "e1");
        Intrinsics.checkNotNullParameter(e2, "e2");
        return this.a.onScroll(e1, e2, f, f2);
    }
}
