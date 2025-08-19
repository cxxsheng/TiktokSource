package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063650dg0 {
    public final InterfaceC1063680dg3 LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public final void LIZIZ() {
        if (this.LJFF) {
            this.LIZLLL = true;
            this.LJ = false;
            this.LIZJ = System.currentTimeMillis();
        } else {
            this.LIZIZ = 0L;
            this.LIZJ = System.currentTimeMillis();
            this.LIZLLL = true;
            this.LJ = false;
        }
    }

    public final void LIZJ() {
        if (this.LIZLLL) {
            long jCurrentTimeMillis = this.LIZIZ + (System.currentTimeMillis() - this.LIZJ);
            this.LIZIZ = jCurrentTimeMillis;
            this.LIZ.onEvent(jCurrentTimeMillis);
            this.LIZLLL = false;
            this.LJ = false;
            this.LIZIZ = 0L;
            this.LIZJ = 0L;
        }
        if (this.LJ) {
            this.LIZ.onEvent(this.LIZIZ);
            this.LIZLLL = false;
            this.LJ = false;
            this.LIZIZ = 0L;
            this.LIZJ = 0L;
        }
    }

    public C1063650dg0(InterfaceC1063680dg3 reportTime) {
        Intrinsics.checkNotNullParameter(reportTime, "reportTime");
        this.LIZ = reportTime;
    }

    public final void LIZ(boolean z) {
        if (!this.LIZLLL) {
            return;
        }
        this.LJ = true;
        this.LIZLLL = false;
        long jCurrentTimeMillis = this.LIZIZ + (System.currentTimeMillis() - this.LIZJ);
        this.LIZIZ = jCurrentTimeMillis;
        if (z) {
            this.LIZ.onEvent(jCurrentTimeMillis);
            this.LIZIZ = 0L;
        }
    }
}
