package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IHr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384961IHr extends AbstractC2384951IHq {
    public static final PointF LJIILJJIL = new PointF();
    public final InterfaceC2385001IHv LJIIIIZZ;
    public PointF LJIIIZ;
    public PointF LJIIJ;
    public final PointF LJIIJJI;
    public PointF LJIIL;
    public final PointF LJIILIIL;

    public static PointF LIZJ(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        float x = 0.0f;
        float y = 0.0f;
        for (int i = 0; i < pointerCount; i++) {
            x += motionEvent.getX(i);
            y += motionEvent.getY(i);
        }
        float f = pointerCount;
        return new PointF(x / f, y / f);
    }

    @Override // X.AbstractC2384951IHq
    public final void LIZIZ(MotionEvent curr) {
        PointF pointF;
        Intrinsics.checkNotNullParameter(curr, "curr");
        super.LIZIZ(curr);
        MotionEvent motionEvent = this.LIZLLL;
        this.LJIIIZ = LIZJ(curr);
        Intrinsics.checkNotNull(motionEvent);
        this.LJIIJ = LIZJ(motionEvent);
        if (motionEvent.getPointerCount() != curr.getPointerCount()) {
            pointF = LJIILJJIL;
        } else {
            PointF pointF2 = this.LJIIIZ;
            Intrinsics.checkNotNull(pointF2);
            float f = pointF2.x;
            PointF pointF3 = this.LJIIJ;
            Intrinsics.checkNotNull(pointF3);
            float f2 = f - pointF3.x;
            PointF pointF4 = this.LJIIIZ;
            Intrinsics.checkNotNull(pointF4);
            float f3 = pointF4.y;
            PointF pointF5 = this.LJIIJ;
            Intrinsics.checkNotNull(pointF5);
            pointF = new PointF(f2, f3 - pointF5.y);
        }
        this.LJIIL = pointF;
        PointF pointF6 = this.LJIIJJI;
        pointF6.x += pointF.x;
        pointF6.y += pointF.y;
        this.LJIILIIL.x = curr.getRawX();
        this.LJIILIIL.y = curr.getRawY();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2384961IHr(Context context, C2384971IHs mListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LJIIIIZZ = mListener;
        this.LJIIJJI = new PointF();
        this.LJIIL = new PointF();
        this.LJIILIIL = new PointF();
    }

    public final void LIZLLL(int i, MotionEvent event) {
        MotionEvent motionEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 6) {
                        MotionEvent motionEvent2 = this.LIZLLL;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.LIZLLL = MotionEvent.obtain(event);
                        return;
                    }
                    return;
                }
            } else {
                if (this.LIZLLL == null) {
                    return;
                }
                LIZIZ(event);
                MotionEvent motionEvent3 = this.LJ;
                if (motionEvent3 == null || (motionEvent = this.LIZJ) == null) {
                    return;
                }
                float x = motionEvent3.getX() - motionEvent.getX();
                float y = motionEvent3.getY() - motionEvent.getY();
                float f = (x * x) + (y * y);
                int i2 = this.LJII;
                if (f <= i2 * i2 || this.LJFF / this.LJI <= 0.67f) {
                    return;
                }
                this.LJIIIIZZ.LJI(this);
                MotionEvent motionEvent4 = this.LIZLLL;
                Intrinsics.checkNotNull(motionEvent4);
                motionEvent4.recycle();
                this.LIZLLL = MotionEvent.obtain(event);
                return;
            }
        }
        this.LJIIIIZZ.LJIIIIZZ(this);
        LIZ();
    }

    public final void LJ(int i, MotionEvent event) {
        float rawX;
        Intrinsics.checkNotNullParameter(event, "event");
        if (i != 0) {
            if (i == 2) {
                InterfaceC2385001IHv interfaceC2385001IHv = this.LJIIIIZZ;
                MotionEvent motionEvent = this.LIZLLL;
                float rawY = -1.0f;
                if (motionEvent == null) {
                    rawX = -1.0f;
                } else {
                    Intrinsics.checkNotNull(motionEvent);
                    rawX = motionEvent.getRawX();
                }
                MotionEvent motionEvent2 = this.LIZLLL;
                if (motionEvent2 != null) {
                    Intrinsics.checkNotNull(motionEvent2);
                    rawY = motionEvent2.getRawY();
                }
                interfaceC2385001IHv.LJII(this, rawX, rawY);
                this.LIZIZ = true;
                return;
            }
            return;
        }
        LIZ();
        PointF pointF = this.LJIIJJI;
        pointF.x = 0.0f;
        pointF.y = 0.0f;
        this.LIZJ = MotionEvent.obtain(event);
        this.LIZLLL = MotionEvent.obtain(event);
        LIZIZ(event);
    }
}
