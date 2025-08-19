package X;

/* renamed from: X.13o2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20162313o2 implements InterfaceC20162413o3 {
    public double LIZ = Double.NaN;
    public final double LIZIZ;

    @Override // X.InterfaceC20162413o3
    public final void getType() {
    }

    @Override // X.InterfaceC20162413o3
    public final double getValue() {
        return this.LIZ;
    }

    public C20162313o2(double d) {
        this.LIZIZ = d;
    }

    @Override // X.InterfaceC20162413o3
    public final void LIZ(double d) {
        if (Double.isNaN(this.LIZ)) {
            this.LIZ = d;
        } else {
            double d2 = this.LIZIZ;
            this.LIZ = (d * d2) + ((1.0d - d2) * this.LIZ);
        }
    }
}
