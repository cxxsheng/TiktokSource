package X;

/* renamed from: X.1HpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2373651HpA implements InterfaceC2373711HpG {
    public int LIZ;

    @Override // X.InterfaceC2373711HpG
    public final void LIZ(C2373591Hp4 c2373591Hp4) {
        LIZLLL(c2373591Hp4);
    }

    @Override // X.InterfaceC2373711HpG
    public final void LIZIZ(C2373641Hp9 c2373641Hp9) {
        LIZLLL(c2373641Hp9);
    }

    @Override // X.InterfaceC2373711HpG
    public final void LIZJ(C2373631Hp8 c2373631Hp8) {
        LIZLLL(c2373631Hp8);
    }

    public final void LIZLLL(AbstractC2373601Hp5 abstractC2373601Hp5) {
        int iLIZJ;
        C2372881Hnv c2372881Hnv = abstractC2373601Hp5.c;
        if (c2372881Hnv != null && (iLIZJ = c2372881Hnv.a + c2372881Hnv.LIZJ()) > this.LIZ) {
            this.LIZ = iLIZJ;
        }
        C2373401Hol c2373401Hol = abstractC2373601Hp5.d;
        int length = c2373401Hol.b.length;
        for (int i = 0; i < length; i++) {
            C2372881Hnv c2372881HnvLJI = c2373401Hol.LJI(i);
            int iLIZJ2 = c2372881HnvLJI.a + c2372881HnvLJI.LIZJ();
            if (iLIZJ2 > this.LIZ) {
                this.LIZ = iLIZJ2;
            }
        }
    }
}
