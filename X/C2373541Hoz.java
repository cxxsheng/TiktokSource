package X;

/* renamed from: X.1Hoz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2373541Hoz implements InterfaceC2373711HpG {
    public final C2373241HoV LIZ;
    public C2373141HoL LIZIZ;
    public C2373071HoE LIZJ;
    public final /* synthetic */ C2373551Hp0 LIZLLL;

    public final void LIZLLL(AbstractC2373351Hog abstractC2373351Hog) {
        this.LIZ.LIZ.LIZ(abstractC2373351Hog);
    }

    @Override // X.InterfaceC2373711HpG
    public void LIZIZ(C2373641Hp9 c2373641Hp9) {
        AbstractC2373351Hog c2373441Hop;
        C2374471HqU c2374471HqU = c2373641Hp9.a;
        int i = c2374471HqU.LIZ;
        if (i == 54 || i == 56) {
            return;
        }
        C2373121HoJ c2373121HoJ = c2373641Hp9.b;
        C2373421Hon c2373421HonLIZ = C2374441HqR.LIZ(c2373641Hp9);
        int i2 = c2374471HqU.LJ;
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 6) {
                        throw new RuntimeException("shouldn't happen");
                    }
                    c2373441Hop = new C2373441Hop(c2373421HonLIZ, c2373121HoJ, C2373551Hp0.LIZ(c2373641Hp9, c2373641Hp9.c));
                } else {
                    c2373441Hop = new C2373521Hox(c2373421HonLIZ, c2373121HoJ, C2373551Hp0.LIZ(c2373641Hp9, c2373641Hp9.c), this.LIZLLL.LIZJ.LIZ[this.LIZIZ.LIZJ.LJ(1)]);
                }
            } else {
                return;
            }
        } else {
            c2373441Hop = new C2373441Hop(c2373421HonLIZ, c2373121HoJ, C2373551Hp0.LIZ(c2373641Hp9, c2373641Hp9.c));
        }
        LIZLLL(c2373441Hop);
    }

    @Override // X.InterfaceC2373711HpG
    public void LIZJ(C2373631Hp8 c2373631Hp8) {
        C2373121HoJ c2373121HoJ = c2373631Hp8.b;
        C2373421Hon c2373421HonLIZ = C2374441HqR.LIZ(c2373631Hp8);
        C2374471HqU c2374471HqU = c2373631Hp8.a;
        int i = c2374471HqU.LIZ;
        if (c2374471HqU.LJ == 1) {
            if (i == 3) {
                C2373551Hp0 c2373551Hp0 = this.LIZLLL;
                if (!c2373551Hp0.LJIIIIZZ) {
                    C2372881Hnv c2372881Hnv = c2373631Hp8.c;
                    LIZLLL(new C2373441Hop(c2373421HonLIZ, c2373121HoJ, C2373401Hol.LJIIIIZZ(c2372881Hnv, C2372881Hnv.LIZLLL((c2373551Hp0.LJFF - c2373551Hp0.LJII) + ((AbstractC2374641Hql) c2373631Hp8.e).a, c2372881Hnv.getType()))));
                    return;
                }
                return;
            }
            LIZLLL(new C2373361Hoh(c2373421HonLIZ, c2373121HoJ, C2373551Hp0.LIZ(c2373631Hp8, c2373631Hp8.c), c2373631Hp8.e));
            return;
        }
        throw new RuntimeException("shouldn't happen");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    @Override // X.InterfaceC2373711HpG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZ(X.C2373591Hp4 r10) {
        /*
            r9 = this;
            X.1HoJ r6 = r10.b
            X.1Hon r5 = X.C2374441HqR.LIZ(r10)
            X.1HqU r4 = r10.a
            X.1Hnt r3 = r10.e
            int r1 = r4.LJ
            r0 = 6
            if (r1 != r0) goto L8d
            X.1HoE r0 = r9.LIZJ
            r9.LIZLLL(r0)
            boolean r0 = r4.LJFF
            if (r0 == 0) goto L23
            X.1Hol r1 = r10.d
            X.1Hoh r0 = new X.1Hoh
            r0.<init>(r5, r6, r1, r3)
            r9.LIZLLL(r0)
            return
        L23:
            X.1HoL r0 = r9.LIZIZ
            int r1 = r0.LIZLLL
            r7 = 0
            if (r1 < 0) goto L75
            X.1Hp0 r0 = r9.LIZLLL
            X.1HpH r0 = r0.LIZ
            X.1HoK r0 = r0.LIZ
            X.1HoL r0 = r0.LJIIIIZZ(r1)
            X.1HoN r0 = r0.LIZIZ
            X.1Hp5 r2 = r0.LJI(r7)
            X.1HqU r0 = r2.a
            int r1 = r0.LIZ
            r0 = 56
            if (r1 != r0) goto L75
            X.1Hnv r8 = r2.c
        L44:
            X.1Hol r2 = X.C2373551Hp0.LIZ(r10, r8)
            boolean r0 = r5.LJ
            if (r0 != 0) goto L73
            int r1 = r4.LIZ
            r0 = 43
            if (r1 == r0) goto L73
            r0 = 0
        L53:
            if (r8 == 0) goto L56
            r7 = 1
        L56:
            if (r0 != r7) goto L77
            int r1 = r4.LIZ
            r0 = 41
            if (r1 != r0) goto L6d
            int r1 = r5.LIZ
            r0 = 35
            if (r1 == r0) goto L6d
            X.1Hop r0 = new X.1Hop
            r0.<init>(r5, r6, r2)
        L69:
            r9.LIZLLL(r0)
            return
        L6d:
            X.1Hoh r0 = new X.1Hoh
            r0.<init>(r5, r6, r2, r3)
            goto L69
        L73:
            r0 = 1
            goto L53
        L75:
            r8 = 0
            goto L44
        L77:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Insn with result/move-result-pseudo mismatch "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L8d:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Expected BRANCH_THROW got "
            r1.append(r0)
            int r0 = r4.LJ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2373541Hoz.LIZ(X.1Hp4):void");
    }

    public C2373541Hoz(C2373551Hp0 c2373551Hp0, C2373241HoV c2373241HoV) {
        this.LIZLLL = c2373551Hp0;
        this.LIZ = c2373241HoV;
    }
}
