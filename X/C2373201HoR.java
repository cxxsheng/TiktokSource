package X;

/* renamed from: X.1HoR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373201HoR {
    public final C2373071HoE[] LIZ;
    public final C2373071HoE[] LIZIZ;
    public final C2373071HoE[] LIZJ;

    public C2373201HoR(C2373721HpH c2373721HpH) {
        int iLJI = c2373721HpH.LIZ.LJI();
        this.LIZ = new C2373071HoE[iLJI];
        this.LIZIZ = new C2373071HoE[iLJI];
        this.LIZJ = new C2373071HoE[iLJI];
        C2373131HoK c2373131HoK = c2373721HpH.LIZ;
        int length = c2373131HoK.b.length;
        for (int i = 0; i < length; i++) {
            C2373141HoL c2373141HoLLJII = c2373131HoK.LJII(i);
            int i2 = c2373141HoLLJII.LIZ;
            this.LIZ[i2] = new C2373071HoE(c2373141HoLLJII.LIZIZ.LJI(0).b);
            C2373121HoJ c2373121HoJ = c2373141HoLLJII.LIZIZ.LJI(r1.b.length - 1).b;
            this.LIZIZ[i2] = new C2373071HoE(c2373121HoJ);
            this.LIZJ[i2] = new C2373071HoE(c2373121HoJ);
        }
    }
}
