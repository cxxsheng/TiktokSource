package X;

/* renamed from: X.18dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21371718dc implements InterfaceC21372618dl {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;

    @Override // X.InterfaceC21372618dl
    public final boolean LIZ(float f, float f2) {
        float f3 = f - this.LIZ;
        float f4 = f2 - this.LIZIZ;
        float f5 = (f3 * f3) + (f4 * f4);
        float f6 = this.LIZJ;
        if (f5 <= f6 * f6) {
            return true;
        }
        return false;
    }
}
