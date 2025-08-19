package X;

import android.graphics.PointF;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.vesdk.VETouchPointer;

/* renamed from: X.0RgA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C706150RgA extends AbstractC707570RiS {
    public final IEffectController a;
    public int c;
    public float f;
    public boolean g;
    public int i;
    public int j;
    public Pair<Float, Float> l;
    public float d = 1.0f;
    public float e = 1.0f;
    public final PointF h = new PointF(-2.0f, -2.0f);
    public final PointF k = new PointF();
    public final int b = C706770RhA.LJIIIZ(C2268221DjV.LIZIZ());

    @Override // X.AbstractC707570RiS
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // X.AbstractC707570RiS, X.C1FYZ
    public final void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onPointerDown() {
        return false;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onPointerUp() {
        return false;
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
    public boolean onRotation(float f) {
        this.a.LJIIZILJ(-f);
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public boolean onRotationEnd(float f) {
        this.a.LJIIZILJ(-f);
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onScaleEnd(float f) {
        this.d = 1.0f;
        this.e = 1.0f;
        return true;
    }

    @Override // X.AbstractC707570RiS
    public final boolean LJII(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() < 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = this.e * scaleGestureDetector.getScaleFactor();
        this.e = scaleFactor;
        this.a.LJIILIIL(scaleFactor / this.d, 3.0f);
        this.d = this.e;
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        LJIILIIL(motionEvent.getX(), motionEvent.getY());
        PointF pointF = this.k;
        PointF pointFLJIIL = LJIIL(pointF.x, pointF.y);
        this.a.LJIIIIZZ(pointFLJIIL.x, pointFLJIIL.y);
        return true;
    }

    public C706150RgA(IEffectController iEffectController) {
        this.a = iEffectController;
        C2317371Fga.LJIILJJIL.LIZ();
        this.i = C2382801I9j.LIZ;
        C2317371Fga.LJIILJJIL.LIZ();
        this.j = C2382801I9j.LIZIZ;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public boolean onDoubleClick(MotionEvent motionEvent) {
        LJIILIIL(motionEvent.getX(), motionEvent.getY());
        PointF pointF = this.k;
        PointF pointFLJIIL = LJIIL(pointF.x, pointF.y);
        IEffectController iEffectController = this.a;
        if (iEffectController != null) {
            iEffectController.LJIIL(pointFLJIIL.x, pointFLJIIL.y);
            return true;
        }
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onDown(MotionEvent motionEvent) {
        LJIILIIL(motionEvent.getX(), motionEvent.getY());
        IEffectController iEffectController = this.a;
        PointF pointF = this.k;
        iEffectController.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 0, 0);
        this.g = true;
        return false;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onUp(MotionEvent motionEvent) {
        LJIILIIL(motionEvent.getX(), motionEvent.getY());
        IEffectController iEffectController = this.a;
        PointF pointF = this.k;
        iEffectController.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 2, 0);
        this.g = false;
        return false;
    }

    public void LJIILJJIL(VETouchPointer vETouchPointer, int i) {
        this.a.LJJLIIIJILLIZJL(vETouchPointer, i);
    }

    public final PointF LJIIL(float f, float f2) {
        int i = (this.i - this.b) / 2;
        PointF pointF = new PointF();
        pointF.x = (f + i) / this.i;
        pointF.y = f2 / this.j;
        return pointF;
    }

    public final void LJIILIIL(float f, float f2) {
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        this.c = aVScreenAdaptPresenter.LIZ();
        int iLIZLLL = aVScreenAdaptPresenter.LIZLLL();
        this.k.set(f, f2);
        this.k.offset(0.0f, -iLIZLLL);
    }

    @Override // X.AbstractC707570RiS
    public final void LJIIIIZZ(MotionEvent motionEvent, int[] iArr) {
        LJFF(motionEvent, iArr);
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        LJIILIIL(motionEvent.getX(1) + iArr[0], motionEvent.getY(1) + iArr[1]);
        PointF pointF = this.k;
        PointF pointFLJIIL = LJIIL(pointF.x, pointF.y);
        this.a.LJIIIIZZ(pointFLJIIL.x, pointFLJIIL.y);
    }

    @Override // X.AbstractC707570RiS, X.C1FYZ
    public final void onMultiPointerUp(MotionEvent motionEvent, int[] iArr) {
        LJFF(motionEvent, iArr);
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        LJIILIIL(motionEvent.getX(1) + iArr[0], motionEvent.getY(1) + iArr[1]);
        IEffectController iEffectController = this.a;
        PointF pointF = this.k;
        iEffectController.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 2, 0);
        this.g = false;
    }

    @Override // X.AbstractC707570RiS, X.C1FYZ
    public final void onMultiPointerDown(MotionEvent motionEvent, int[] iArr) {
        LJFF(motionEvent, iArr);
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        LJIILIIL(motionEvent.getX(1) + iArr[0], motionEvent.getY(1) + iArr[1]);
        IEffectController iEffectController = this.a;
        PointF pointF = this.k;
        iEffectController.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 0, 0);
        this.g = true;
        this.l = new Pair<>(Float.valueOf(motionEvent.getX(1)), Float.valueOf(motionEvent.getY(1)));
    }

    @Override // X.AbstractC707570RiS, X.C1FYZ
    public final void onMultiPointerMove(MotionEvent motionEvent, int[] iArr) {
        Pair<Float, Float> pair;
        LJFF(motionEvent, iArr);
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        if (this.g && (pair = this.l) != null) {
            this.h.x = ((Float) pair.first).floatValue() + iArr[0];
            this.h.y = ((Float) this.l.second).floatValue() + iArr[1];
            this.g = false;
        }
        float x = (motionEvent.getX(1) + iArr[0]) - this.h.x;
        float y = (motionEvent.getY(1) + iArr[1]) - this.h.y;
        LJIILIIL(motionEvent.getX(1) + iArr[0], motionEvent.getY(1) + iArr[1]);
        IEffectController iEffectController = this.a;
        PointF pointF = this.k;
        float f = pointF.x;
        float f2 = this.b;
        float f3 = pointF.y;
        float f4 = this.c;
        iEffectController.LJIILJJIL(f / f2, f3 / f4, x / f2, y / f4, 1.0f);
        this.h.x = motionEvent.getX(1) + iArr[0];
        this.h.y = motionEvent.getY(1) + iArr[1];
        Pair<Float, Float> pair2 = this.l;
        if (pair2 != null && ((Float) pair2.first).floatValue() + iArr[0] != this.f) {
            this.f = ((Float) this.l.first).floatValue() + iArr[0];
        }
    }

    @Override // X.AbstractC707570RiS
    public final void LJIIIZ(VETouchPointer vETouchPointer, int i, boolean z) {
        LJIILIIL(vETouchPointer.getX(), vETouchPointer.getY());
        vETouchPointer.setX(this.k.x / this.b);
        vETouchPointer.setY(this.k.y / this.c);
        if (z) {
            this.a.LJJLIIIJILLIZJL(vETouchPointer, i);
        } else {
            LJIILJJIL(vETouchPointer, i);
        }
    }

    @Override // X.AbstractC707570RiS
    public final void LJIIJJI(VETouchPointer vETouchPointer, MotionEvent motionEvent, boolean z) {
        LJIILIIL(vETouchPointer.getX(), vETouchPointer.getY());
        vETouchPointer.setX(this.k.x / this.b);
        vETouchPointer.setY(this.k.y / this.c);
        if (z) {
            this.a.LJJLIIIJILLIZJL(vETouchPointer, motionEvent.getPointerCount());
        } else {
            LJIILJJIL(vETouchPointer, motionEvent.getPointerCount());
        }
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.g) {
            this.h.x = motionEvent.getX();
            this.h.y = motionEvent.getY();
            this.g = false;
        }
        float x = motionEvent2.getX() - this.h.x;
        float y = motionEvent2.getY() - this.h.y;
        LJIILIIL(motionEvent2.getX(), motionEvent2.getY());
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
