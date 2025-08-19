package X;

/* renamed from: X.1ERV, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ERV implements InterfaceC2285471ERa {
    public final int LIZ;
    public final float[] LIZIZ;

    @Override // X.InterfaceC2285471ERa
    public final int LIZ() {
        return this.LIZ;
    }

    public C1ERV(int i, float[] fArr) {
        boolean z;
        this.LIZ = i;
        if (fArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        C1ERJ.LIZ(fArr, "data", z);
        this.LIZIZ = fArr;
    }
}
