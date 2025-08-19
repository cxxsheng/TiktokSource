package X;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.vesdk.VETouchPointer;

/* renamed from: X.0Rg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706140Rg9 extends AbstractC707570RiS {
    public final IEffectController a;
    public int c;
    public float f;
    public boolean g;
    public int i;
    public int j;
    public float d = 1.0f;
    public float e = 1.0f;
    public final PointF h = new PointF(-2.0f, -2.0f);
    public final PointF k = new PointF();
    public final int b = C706770RhA.LJIIIZ(C2268221DjV.LIZIZ());

    @Override // X.AbstractC707570RiS
    public final void LJIIIIZZ(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // X.AbstractC707570RiS, X.C1FYZ
    public final void onMultiPointerDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC707570RiS, X.C1FYZ
    public final void onMultiPointerMove(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC707570RiS, X.C1FYZ
    public final void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC707570RiS, X.C1FYZ
    public final void onMultiPointerUp(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onRotationBegin(C1FYP c1fyp) {
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // X.C1FYZ
    public final C0RCS scene() {
        return C706260RgL.LIZLLL;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onRotation(float f) {
        this.a.LJIIZILJ(-f);
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onRotationEnd(float f) {
        this.a.LJIIZILJ(-f);
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onScaleEnd(float f) {
        this.d = 1.0f;
        this.e = 1.0f;
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = this.e * scaleGestureDetector.getScaleFactor();
        this.e = scaleFactor;
        this.a.LJIILIIL(scaleFactor / this.d, 3.0f);
        this.d = this.e;
        return true;
    }

    public C706140Rg9(IEffectController iEffectController) {
        this.a = iEffectController;
        C2317371Fga.LJIILJJIL.LIZ();
        this.i = C2382801I9j.LIZ;
        C2317371Fga.LJIILJJIL.LIZ();
        this.j = C2382801I9j.LIZIZ;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        LJIIL(motionEvent.getX(), motionEvent.getY());
        PointF pointF = this.k;
        float f = pointF.x;
        float f2 = pointF.y;
        int i = (this.i - this.b) / 2;
        PointF pointF2 = new PointF();
        float f3 = (f + i) / this.i;
        pointF2.x = f3;
        float f4 = f2 / this.j;
        pointF2.y = f4;
        IEffectController iEffectController = this.a;
        if (iEffectController != null) {
            iEffectController.LJIIL(f3, f4);
            return true;
        }
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onDown(MotionEvent motionEvent) {
        LJIIL(motionEvent.getX(), motionEvent.getY());
        IEffectController iEffectController = this.a;
        PointF pointF = this.k;
        iEffectController.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 0, 0);
        this.g = true;
        return false;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        LJIIL(motionEvent.getX(), motionEvent.getY());
        PointF pointF = this.k;
        float f = pointF.x;
        float f2 = pointF.y;
        int i = (this.i - this.b) / 2;
        PointF pointF2 = new PointF();
        float f3 = (f + i) / this.i;
        pointF2.x = f3;
        float f4 = f2 / this.j;
        pointF2.y = f4;
        this.a.LJIIIIZZ(f3, f4);
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onUp(MotionEvent motionEvent) {
        LJIIL(motionEvent.getX(), motionEvent.getY());
        IEffectController iEffectController = this.a;
        PointF pointF = this.k;
        iEffectController.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 2, 0);
        this.g = false;
        return false;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean LIZJ(MotionEvent motionEvent, View view) {
        LJIIL(motionEvent.getX(), motionEvent.getY());
        IEffectController iEffectController = this.a;
        PointF pointF = this.k;
        iEffectController.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 3, 5);
        return false;
    }

    public final void LJIIL(float f, float f2) {
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        this.c = aVScreenAdaptPresenter.LIZ();
        int iLIZLLL = aVScreenAdaptPresenter.LIZLLL();
        int i = (this.i - this.b) / 2;
        this.k.set(f, f2);
        this.k.offset(i, -iLIZLLL);
    }

    @Override // X.AbstractC707570RiS
    public final void LJIIJJI(VETouchPointer vETouchPointer, MotionEvent motionEvent, boolean z) {
        LJIIL(vETouchPointer.getX(), vETouchPointer.getY());
        vETouchPointer.setX(this.k.x / this.i);
        vETouchPointer.setY(this.k.y / this.j);
        this.a.LJJLIIIJILLIZJL(vETouchPointer, motionEvent.getPointerCount());
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.g) {
            this.h.x = motionEvent.getX();
            this.h.y = motionEvent.getY();
            this.g = false;
        }
        float x = motionEvent2.getX() - this.h.x;
        float y = motionEvent2.getY() - this.h.y;
        LJIIL(motionEvent2.getX(), motionEvent2.getY());
        IEffectController iEffectController = this.a;
        PointF pointF = this.k;
        float f3 = pointF.x;
        float f4 = this.b;
        float f5 = pointF.y;
        float f6 = this.c;
        iEffectController.LJIILJJIL(f3 / f4, f5 / f6, x / f4, y / f6, 1.0f);
        this.h.x = motionEvent2.getX();
        this.h.y = motionEvent2.getY();
        if (motionEvent != null && motionEvent.getX() != this.f) {
            this.f = motionEvent.getX();
            return true;
        }
        return true;
    }
}
