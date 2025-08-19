package X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.1IHN, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IHN implements C1IHR {
    public final float a;
    public final float b;
    public final C1IHG c;
    public int d;
    public final /* synthetic */ C1IHO e;

    @Override // X.C1IHR
    public final int LIZIZ() {
        return this.d;
    }

    @Override // X.C1IHR
    public final boolean LIZLLL() {
        C1IHO c1iho = this.e;
        C1IHM c1ihm = c1iho.e;
        C1IHR c1ihr = c1iho.f;
        c1iho.f = c1ihm;
        c1ihm.LJFF(c1ihr);
        return false;
    }

    public final void LIZJ(C1IHR c1ihr) {
        int i;
        C1IHO c1iho = this.e;
        if (c1iho.a.LIZJ) {
            i = 1;
        } else {
            i = 2;
        }
        this.d = i;
        c1iho.g.LIZ(c1ihr.LIZIZ(), this.d);
    }

    @Override // X.C1IHR
    public final boolean LIZ(MotionEvent motionEvent) {
        float f;
        if (this.e.a.LIZ != motionEvent.getPointerId(0)) {
            C1IHO c1iho = this.e;
            C1IHM c1ihm = c1iho.e;
            C1IHR c1ihr = c1iho.f;
            c1iho.f = c1ihm;
            c1ihm.LJFF(c1ihr);
            return true;
        }
        View view = this.e.b.getView();
        if (!this.c.LIZ(motionEvent, view)) {
            return true;
        }
        C1IHG c1ihg = this.c;
        float f2 = c1ihg.LIZIZ;
        boolean z = c1ihg.LIZJ;
        C1IHO c1iho2 = this.e;
        C1IHQ c1ihq = c1iho2.a;
        boolean z2 = c1ihq.LIZJ;
        if (z == z2) {
            f = this.a;
        } else {
            f = this.b;
        }
        float f3 = f2 / f;
        float f4 = c1ihg.LIZ + f3;
        if (!z2 ? !z || f4 < c1ihq.LIZIZ : z || f4 > c1ihq.LIZIZ) {
            if (view.getParent() != null) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
            }
            long eventTime = motionEvent.getEventTime() - motionEvent.getHistoricalEventTime(0);
            if (eventTime > 0) {
                this.e.i = f3 / eventTime;
            }
            this.e.LIZLLL(f4, view);
            this.e.h.LIZ(f4);
            return true;
        }
        c1iho2.LJ(view, c1ihq.LIZIZ, motionEvent);
        this.e.h.LIZ(0.0f);
        C1IHO c1iho3 = this.e;
        C1IHP c1ihp = c1iho3.c;
        C1IHR c1ihr2 = c1iho3.f;
        c1iho3.f = c1ihp;
        c1ihp.LIZJ(c1ihr2);
        return true;
    }

    public C1IHN(C1IHO c1iho, float f, float f2) {
        this.e = c1iho;
        this.c = c1iho.LIZJ();
        this.a = f;
        this.b = f2;
    }
}
