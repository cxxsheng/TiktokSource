package X;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;

/* renamed from: X.0RgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706210RgG extends AbstractC707570RiS {
    public final InterfaceC2352261Gvl a;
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

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        LJIILIIL(motionEvent.getX(), motionEvent.getY());
        PointF pointF = this.k;
        PointF pointFLJIIL = LJIIL(pointF.x, pointF.y);
        this.a.LJIIIIZZ(pointFLJIIL.x, pointFLJIIL.y);
        return true;
    }

    public C706210RgG(InterfaceC2352261Gvl interfaceC2352261Gvl) {
        this.a = interfaceC2352261Gvl;
        C2317371Fga.LJIILJJIL.LIZ();
        this.i = C2382801I9j.LIZ;
        C2317371Fga.LJIILJJIL.LIZ();
        this.j = C2382801I9j.LIZIZ;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        LJIILIIL(motionEvent.getX(), motionEvent.getY());
        PointF pointF = this.k;
        PointF pointFLJIIL = LJIIL(pointF.x, pointF.y);
        InterfaceC2352261Gvl interfaceC2352261Gvl = this.a;
        if (interfaceC2352261Gvl != null) {
            interfaceC2352261Gvl.LJIIL(pointFLJIIL.x, pointFLJIIL.y);
            return true;
        }
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onDown(MotionEvent motionEvent) {
        LJIILIIL(motionEvent.getX(), motionEvent.getY());
        InterfaceC2352261Gvl interfaceC2352261Gvl = this.a;
        PointF pointF = this.k;
        interfaceC2352261Gvl.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 0, 0);
        this.g = true;
        return false;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onUp(MotionEvent motionEvent) {
        LJIILIIL(motionEvent.getX(), motionEvent.getY());
        InterfaceC2352261Gvl interfaceC2352261Gvl = this.a;
        PointF pointF = this.k;
        interfaceC2352261Gvl.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 2, 0);
        this.g = false;
        return false;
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

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.g) {
            this.h.x = motionEvent.getX();
            this.h.y = motionEvent.getY();
            this.g = false;
        }
        float x = motionEvent2.getX() - this.h.x;
        float y = motionEvent2.getY() - this.h.y;
        LJIILIIL(motionEvent2.getX(), motionEvent2.getY());
        InterfaceC2352261Gvl interfaceC2352261Gvl = this.a;
        PointF pointF = this.k;
        float f3 = pointF.x;
        float f4 = this.b;
        float f5 = pointF.y;
        float f6 = this.c;
        interfaceC2352261Gvl.LJIILJJIL(f3 / f4, f5 / f6, x / f4, y / f6, 1.0f);
        this.h.x = motionEvent2.getX();
        this.h.y = motionEvent2.getY();
        if (motionEvent != null && motionEvent.getX() != this.f) {
            this.f = motionEvent.getX();
            return true;
        }
        return true;
    }
}
