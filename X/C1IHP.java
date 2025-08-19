package X;

import android.view.MotionEvent;

/* renamed from: X.1IHP, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IHP implements C1IHR {
    public final C1IHG a;
    public final /* synthetic */ C1IHO b;

    @Override // X.C1IHR
    public final int LIZIZ() {
        return 0;
    }

    @Override // X.C1IHR
    public final boolean LIZLLL() {
        return false;
    }

    public C1IHP(C1IHO c1iho) {
        this.b = c1iho;
        this.a = c1iho.LIZJ();
    }

    public final void LIZJ(C1IHR c1ihr) {
        this.b.g.LIZ(c1ihr.LIZIZ(), 0);
    }

    @Override // X.C1IHR
    public final boolean LIZ(MotionEvent motionEvent) {
        if (!this.a.LIZ(motionEvent, this.b.b.getView())) {
            return false;
        }
        if ((!this.b.b.LIZIZ() || !this.a.LIZJ) && (!this.b.b.LIZ() || this.a.LIZJ)) {
            return false;
        }
        this.b.a.LIZ = motionEvent.getPointerId(0);
        C1IHO c1iho = this.b;
        C1IHQ c1ihq = c1iho.a;
        C1IHG c1ihg = this.a;
        c1ihq.LIZIZ = c1ihg.LIZ;
        c1ihq.LIZJ = c1ihg.LIZJ;
        C1IHN c1ihn = c1iho.d;
        C1IHR c1ihr = c1iho.f;
        c1iho.f = c1ihn;
        c1ihn.LIZJ(c1ihr);
        this.b.d.LIZ(motionEvent);
        return true;
    }
}
