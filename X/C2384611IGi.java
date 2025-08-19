package X;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.util.AttributeSet;

/* renamed from: X.1IGi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2384611IGi extends ViewOnTouchListenerC2384601IGh {
    public boolean g2;
    public boolean p2;

    public void setRecordingTime(long j) {
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final void LJIIIZ() {
        LJIIIIZZ(9);
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final void LJIILLIIL(Context context) {
        super.LJIILLIIL(context);
    }

    public void setQuickShootProgressAnimationExpr(boolean z) {
        this.g2 = z;
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final void LJIIJ(Canvas canvas) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i = this.f;
        if (i == 2 || i == 11) {
            LJIILL();
            LJIL();
        }
        if (this.f == 2 && jUptimeMillis - this.u > 300) {
            LJIIIIZZ(3);
        }
        if (this.f == 9 && jUptimeMillis - this.u > 300) {
            LJIIIIZZ(10);
            invalidate();
        }
        if (this.f == 11 && jUptimeMillis - this.u > 300) {
            LJIIIIZZ(3);
            invalidate();
        }
        int i2 = this.f;
        if ((i2 == 4 || i2 == 12) && jUptimeMillis - this.u > 300) {
            LJJI();
            LJJ();
            LJIIIIZZ(1);
            invalidate();
        }
        LJIIJJI(canvas);
        if (this.f != 1) {
            invalidate();
        }
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final void LJIILIIL(Canvas canvas) {
        canvas.save();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f == 2) {
            LJIILL();
            LJIL();
        }
        if (this.f == 2 && jUptimeMillis - this.u > 300) {
            LJIIIIZZ(3);
            LJII(0);
        }
        if (this.f == 9 && jUptimeMillis - this.u > 300) {
            LJIIIIZZ(10);
            LJII(0);
            this.B = false;
            invalidate();
        }
        if (this.f == 11) {
            LJIILL();
            if (jUptimeMillis - this.u > 300) {
                LJIIIIZZ(3);
                LJII(0);
                invalidate();
            }
        }
        int i = this.f;
        if (i == 4 || i == 12) {
            long j = jUptimeMillis - this.u;
            if (j > 300) {
                LJJI();
                LJJ();
                LJIIIIZZ(1);
                LJII(0);
                this.B = false;
                this.s = 0.0f;
                this.f5032t = 0.0f;
                invalidate();
            } else {
                float f = 1.0f - ((j * 1.0f) / 300.0f);
                this.s *= f;
                this.f5032t = f * this.f5032t;
            }
        }
        if (this.f == 3) {
            int i2 = this.i;
            if (i2 == 0) {
                if (jUptimeMillis - this.E > 350 && !this.B) {
                    LJII(2);
                }
            } else if (i2 == 2 && jUptimeMillis - this.v > 200) {
                LJII(1);
                this.T1.LIZ(2);
            }
        }
        LJIIL(this.i, canvas);
        canvas.restore();
        if (this.g2 || jUptimeMillis - this.E <= 350 || this.i == 2 || (getCurrentVolumeKeyAction() & 4) > 0 || (this.f == 3 && this.p2)) {
            if (this.f != 1) {
                invalidate();
                return;
            }
            return;
        }
        int i3 = this.f;
        if (i3 == 1 || i3 == 3) {
            return;
        }
        C1795780wir.LIZ().LJIIIIZZ().LJII();
        if (this.f == 10) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0301  */
    @Override // X.ViewOnTouchListenerC2384601IGh, X.C1658406Up, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2384611IGi.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public C2384611IGi(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.LJIILLIIL(context);
    }
}
