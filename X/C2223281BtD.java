package X;

/* renamed from: X.1BtD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223281BtD extends C2223291BtE {
    public final C1893380zGH LIZJ;

    @Override // X.C2223291BtE, X.InterfaceC2292971EiK
    public final float LIZ() {
        C1893380zGH c1893380zGH;
        int i = this.LIZIZ;
        if (i <= 0 && (c1893380zGH = this.LIZJ) != null) {
            i = c1893380zGH.LIZIZ;
        }
        return -i;
    }

    @Override // X.C2223291BtE, X.InterfaceC2292971EiK
    public final float LIZJ() {
        C1893380zGH c1893380zGH;
        int i = this.LIZ;
        if (i <= 0 && (c1893380zGH = this.LIZJ) != null) {
            i = c1893380zGH.LIZ;
        }
        return i;
    }

    public C2223281BtD(C1893380zGH c1893380zGH, int i, int i2) {
        super(i, i2);
        this.LIZJ = c1893380zGH;
    }
}
