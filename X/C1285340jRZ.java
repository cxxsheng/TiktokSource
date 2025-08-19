package X;

/* renamed from: X.0jRZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1285340jRZ {
    public C1285800jSJ LIZ;
    public C1286160jSt LIZIZ;

    public final synchronized C1285800jSJ LIZ() {
        if (this.LIZ == null) {
            C1285630jS2 c1285630jS2 = new C1285630jS2();
            this.LIZ = new C1285800jSJ(c1285630jS2.LIZ, c1285630jS2.LIZIZ, c1285630jS2.LIZJ);
        }
        return this.LIZ;
    }

    public final synchronized void LIZIZ(C1285800jSJ c1285800jSJ) {
        this.LIZ = c1285800jSJ;
    }
}
