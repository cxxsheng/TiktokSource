package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* renamed from: X.1H0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355051H0q {
    public final InterfaceC2355071H0s LIZ;
    public float LIZIZ;
    public float LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ = 1;
    public float LJIIJJI;
    public float LJIIL;
    public int LJIILIIL;
    public GestureDetector LJIILJJIL;
    public boolean LJIILL;

    public final boolean LIZIZ() {
        if (this.LJIILIIL != 0) {
            return true;
        }
        return false;
    }

    public final float LIZ() {
        boolean z;
        if (LIZIZ()) {
            if (!this.LJIILL ? this.LJFF <= this.LJI : this.LJFF >= this.LJI) {
                z = false;
            } else {
                z = true;
            }
            float fAbs = Math.abs(1.0f - (this.LJFF / this.LJI)) * 0.5f;
            if (this.LJI <= 0.0f) {
                return 1.0f;
            }
            if (z) {
                return 1.0f + fAbs;
            }
            return 1.0f - fAbs;
        }
        float f = this.LJI;
        if (f <= 0.0f) {
            return 1.0f;
        }
        return this.LJFF / f;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2355051H0q.LIZJ(android.view.MotionEvent):void");
    }

    public C2355051H0q(Context context, InterfaceC2355071H0s interfaceC2355071H0s) {
        this.LIZ = interfaceC2355071H0s;
        this.LJIIIZ = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i > 18) {
            this.LIZLLL = true;
            if (this.LJIILJJIL == null) {
                this.LJIILJJIL = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.1H0r
                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                    public final boolean onDoubleTap(MotionEvent motionEvent) {
                        this.a.LJIIJJI = motionEvent.getX();
                        this.a.LJIIL = motionEvent.getY();
                        this.a.LJIILIIL = 1;
                        return true;
                    }
                }, null);
            }
            if (i > 22) {
                this.LJ = true;
            }
        }
    }
}
