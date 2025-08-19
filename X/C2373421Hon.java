package X;

/* renamed from: X.1Hon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373421Hon {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final AbstractC2374091Hps LIZLLL;
    public final boolean LJ;

    public final String toString() {
        return C2374461HqT.LIZ(this.LIZ).LIZIZ;
    }

    public C2373421Hon(int i, int i2, int i3, AbstractC2374091Hps abstractC2374091Hps, boolean z) {
        if (C2373471Hos.LIZ(i)) {
            if (C2373471Hos.LIZ(i2)) {
                if (C2373471Hos.LIZ(i3)) {
                    this.LIZ = i;
                    this.LIZIZ = i2;
                    this.LIZJ = i3;
                    this.LIZLLL = abstractC2374091Hps;
                    this.LJ = z;
                    return;
                }
                throw new IllegalArgumentException("bogus nextOpcode");
            }
            throw new IllegalArgumentException("bogus family");
        }
        throw new IllegalArgumentException("bogus opcode");
    }
}
