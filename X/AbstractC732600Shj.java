package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.TemplateGestureListener;
import com.ss.android.ugc.aweme.tools.infini.nativetext.NativeTextTextStickerGestureInterceptor;

/* renamed from: X.0Shj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC732600Shj implements InterfaceC2312851FYi {
    @Override // X.InterfaceC2312851FYi
    public boolean onDoubleClick(MotionEvent motionEvent) {
        return this instanceof C731880SgZ;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onDown(MotionEvent motionEvent) {
        return this instanceof C732610Shk;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return this instanceof TemplateGestureListener;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onMove(C1FYK c1fyk) {
        return this instanceof NativeTextTextStickerGestureInterceptor;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
        return this instanceof C731880SgZ;
    }

    @Override // X.InterfaceC2312851FYi
    public void onMoveEnd(C1FYK c1fyk) {
    }

    @Override // X.InterfaceC2312851FYi
    public void onMultiPointerDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.InterfaceC2312851FYi
    public void onMultiPointerMove(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.InterfaceC2312851FYi
    public void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.InterfaceC2312851FYi
    public void onMultiPointerSingleTapUp(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.InterfaceC2312851FYi
    public void onMultiPointerUp(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onPointerDown() {
        return this instanceof TemplateGestureListener;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onPointerUp() {
        return this instanceof TemplateGestureListener;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onRotation(float f) {
        return this instanceof NativeTextTextStickerGestureInterceptor;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onRotationBegin(C1FYP c1fyp) {
        return this instanceof C731880SgZ;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onRotationEnd(float f) {
        return this instanceof C1IGN;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        return this instanceof NativeTextTextStickerGestureInterceptor;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return this instanceof C1IGN;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onScaleEnd(float f) {
        return this instanceof C1IGN;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return this instanceof TemplateGestureListener;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public void onTouchEvent(MotionEvent motionEvent) {
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onUp(MotionEvent motionEvent) {
        return this instanceof C731880SgZ;
    }
}
