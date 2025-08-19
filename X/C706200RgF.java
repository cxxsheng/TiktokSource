package X;

import android.graphics.PointF;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.vesdk.VETouchPointer;

/* renamed from: X.0RgF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C706200RgF extends AbstractC707570RiS {
    public final IEffectController a;
    public final int b;
    public int c;
    public boolean d;
    public final PointF e = new PointF(-2.0f, -2.0f);
    public final PointF f = new PointF();

    @Override // X.AbstractC707570RiS
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.C1FYZ
    public final C0RCS scene() {
        return C706260RgL.LIZLLL;
    }

    @Override // X.AbstractC707570RiS
    public final boolean LJII(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() < 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        LJIIL(motionEvent.getX(), motionEvent.getY());
        IEffectController iEffectController = this.a;
        PointF pointF = this.f;
        iEffectController.processTouchEvent(pointF.x / this.b, pointF.y / this.c);
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onDown(MotionEvent motionEvent) {
        LJIIL(motionEvent.getX(), motionEvent.getY());
        IEffectController iEffectController = this.a;
        PointF pointF = this.f;
        iEffectController.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 0, 1);
        this.d = true;
        return false;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onUp(MotionEvent motionEvent) {
        LJIIL(motionEvent.getX(), motionEvent.getY());
        IEffectController iEffectController = this.a;
        PointF pointF = this.f;
        iEffectController.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 2, 1);
        this.d = false;
        return false;
    }

    public void LJIILIIL(VETouchPointer vETouchPointer, int i) {
        this.a.LJJLIIIJILLIZJL(vETouchPointer, i);
    }

    public C706200RgF(FragmentActivity fragmentActivity, IEffectController iEffectController) {
        this.b = C706770RhA.LJIIIZ(fragmentActivity);
        this.a = iEffectController;
    }

    public final void LJIIL(float f, float f2) {
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        this.c = aVScreenAdaptPresenter.LIZ();
        int iLIZLLL = aVScreenAdaptPresenter.LIZLLL();
        this.f.set(f, f2);
        this.f.offset(0.0f, -iLIZLLL);
    }

    @Override // X.AbstractC707570RiS
    public final void LJIIIZ(VETouchPointer vETouchPointer, int i, boolean z) {
        LJIIL(vETouchPointer.getX(), vETouchPointer.getY());
        vETouchPointer.setX(this.f.x / this.b);
        vETouchPointer.setY(this.f.y / this.c);
        if (z) {
            this.a.LJJLIIIJILLIZJL(vETouchPointer, i);
        } else {
            LJIILIIL(vETouchPointer, i);
        }
    }

    @Override // X.AbstractC707570RiS
    public final void LJIIJJI(VETouchPointer vETouchPointer, MotionEvent motionEvent, boolean z) {
        LJIIL(vETouchPointer.getX(), vETouchPointer.getY());
        vETouchPointer.setX(this.f.x / this.b);
        vETouchPointer.setY(this.f.y / this.c);
        if (z) {
            this.a.LJJLIIIJILLIZJL(vETouchPointer, motionEvent.getPointerCount());
        } else {
            LJIILIIL(vETouchPointer, motionEvent.getPointerCount());
        }
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.d) {
            this.e.x = motionEvent.getX();
            this.e.y = motionEvent.getY();
            this.d = false;
        }
        float x = motionEvent2.getX() - this.e.x;
        float y = motionEvent2.getY() - this.e.y;
        LJIIL(motionEvent2.getX(), motionEvent2.getY());
        IEffectController iEffectController = this.a;
        PointF pointF = this.f;
        float f3 = pointF.x;
        float f4 = this.b;
        float f5 = pointF.y;
        float f6 = this.c;
        iEffectController.LJIILJJIL(f3 / f4, f5 / f6, x / f4, y / f6, 1.0f);
        this.e.x = motionEvent2.getX();
        this.e.y = motionEvent2.getY();
        return true;
    }
}
