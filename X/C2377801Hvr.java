package X;

import android.os.SystemClock;
import java.util.ArrayList;

/* renamed from: X.1Hvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377801Hvr implements InterfaceC2377751Hvm {
    public final boolean LIZ;
    public final C2377821Hvt LIZIZ;
    public final C2377791Hvq LIZJ;
    public final C2377851Hvw LIZLLL;
    public C2377781Hvp LJ;

    @Override // X.InterfaceC2377751Hvm
    public final void end() {
        C2377791Hvq c2377791Hvq = this.LIZJ;
        c2377791Hvq.LIZLLL = false;
        c2377791Hvq.LIZJ = 0;
        if (this.LIZIZ.LIZ) {
            SystemClock.uptimeMillis();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Hvw] */
    public C2377801Hvr() {
        boolean z = C667602cJ.LIZ;
        this.LIZ = z;
        this.LIZIZ = new C2377821Hvt(z);
        C2377791Hvq c2377791Hvq = new C2377791Hvq(this);
        this.LIZJ = c2377791Hvq;
        this.LIZLLL = new Object() { // from class: X.1Hvw
        };
        C661402bJ c661402bJLIZ = C661402bJ.LIZ();
        AbstractC660702bC abstractC660702bC = c661402bJLIZ.LIZLLL;
        if (abstractC660702bC != null && abstractC660702bC.LIZJ != 3 && !((ArrayList) c661402bJLIZ.LJFF).contains(c2377791Hvq)) {
            ((ArrayList) c661402bJLIZ.LJFF).add(c2377791Hvq);
        }
    }

    @Override // X.InterfaceC2377751Hvm
    public final void LIZ(C2377781Hvp c2377781Hvp) {
        this.LJ = c2377781Hvp;
        this.LIZJ.LIZLLL = true;
        C2377821Hvt c2377821Hvt = this.LIZIZ;
        c2377821Hvt.LIZIZ = 0;
        c2377821Hvt.LIZJ = 0;
        c2377821Hvt.LIZLLL = 0;
        c2377821Hvt.LJ = 0L;
        if (c2377821Hvt.LIZ) {
            SystemClock.uptimeMillis();
        }
    }
}
