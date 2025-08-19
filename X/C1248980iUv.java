package X;

/* renamed from: X.0iUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248980iUv implements InterfaceC1247010iRk {
    public InterfaceC1247000iRj LIZ;
    public final int LIZIZ;
    public final C1249000iUx LIZJ;

    public C1248980iUv(int i, C1249000iUx c1249000iUx) {
        this.LIZIZ = i;
        this.LIZJ = c1249000iUx;
        C1249040iV1.LJIIJ.add(new InterfaceC1249020iUz() { // from class: X.0iUw
            @Override // X.InterfaceC1249020iUz
            public final void LIZ() {
                C1248980iUv c1248980iUv = this.LIZ;
                C1249000iUx c1249000iUx2 = c1248980iUv.LIZJ;
                c1249000iUx2.LIZ = 0L;
                c1249000iUx2.LIZIZ = 0L;
                InterfaceC1247000iRj interfaceC1247000iRj = c1248980iUv.LIZ;
                if (interfaceC1247000iRj != null) {
                    interfaceC1247000iRj.clear();
                }
            }
        });
    }

    @Override // X.InterfaceC1247010iRk
    public final boolean LIZ(InterfaceC1247000iRj interfaceC1247000iRj, String str) {
        if (2 != this.LIZIZ) {
            return true;
        }
        this.LIZ = interfaceC1247000iRj;
        boolean zLIZ = interfaceC1247000iRj.LIZ(str);
        boolean zLIZ2 = this.LIZJ.LIZ();
        C1249000iUx c1249000iUx = this.LIZJ;
        c1249000iUx.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1249000iUx.LIZ == 0) {
            c1249000iUx.LIZ = jCurrentTimeMillis;
        }
        c1249000iUx.LIZIZ = jCurrentTimeMillis;
        if (!zLIZ || !C1249040iV1.LIZLLL || zLIZ2) {
            return true;
        }
        return false;
    }
}
