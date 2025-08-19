package X;

/* renamed from: X.1Hp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373551Hp0 {
    public final C2373721HpH LIZ;
    public final C2373201HoR LIZJ;
    public final C2373241HoV LIZLLL;
    public final C2373541Hoz LJ;
    public final int LJFF;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final int LIZIZ = 1;
    public int[] LJI = null;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2373401Hol LIZ(X.AbstractC2373601Hp5 r6, X.C2372881Hnv r7) {
        /*
            X.1Hol r5 = r6.d
            X.1HqU r0 = r6.a
            int r1 = r0.LIZ
            r0 = 14
            r4 = 0
            r2 = 1
            if (r1 == r0) goto L16
            r0 = 16
            if (r1 == r0) goto L16
            switch(r1) {
                case 20: goto L16;
                case 21: goto L16;
                case 22: goto L16;
                default: goto L13;
            }
        L13:
            if (r7 != 0) goto L32
            return r5
        L16:
            java.lang.Object[] r0 = r5.b
            int r1 = r0.length
            r0 = 2
            if (r1 != r0) goto L13
            int r1 = r7.a
            X.1Hnv r0 = r5.LJI(r2)
            int r0 = r0.a
            if (r1 != r0) goto L32
            X.1Hnv r1 = r5.LJI(r2)
            X.1Hnv r0 = r5.LJI(r4)
            X.1Hol r5 = X.C2373401Hol.LJIIIIZZ(r1, r0)
        L32:
            java.lang.Object[] r0 = r5.b
            int r3 = r0.length
            X.1Hol r2 = new X.1Hol
            int r0 = r3 + 1
            r2.<init>(r0)
            r0 = 0
        L3d:
            if (r0 >= r3) goto L4a
            int r1 = r0 + 1
            java.lang.Object r0 = r5.LIZLLL(r0)
            r2.LJ(r1, r0)
            r0 = r1
            goto L3d
        L4a:
            r2.LJ(r4, r7)
            boolean r0 = r5.a
            r0 = r0 ^ 1
            if (r0 == 0) goto L55
            r2.a = r4
        L55:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2373551Hp0.LIZ(X.1Hp5, X.1Hnv):X.1Hol");
    }

    public C2373551Hp0(C2373721HpH c2373721HpH, final int i, C2373751HpK c2373751HpK) {
        this.LIZ = c2373721HpH;
        this.LIZJ = new C2373201HoR(c2373721HpH);
        this.LJII = i;
        final boolean[] zArr = {true};
        C2373131HoK c2373131HoK = c2373721HpH.LIZ;
        if (c2373131HoK.d == -1) {
            C2373651HpA c2373651HpA = new C2373651HpA();
            int length = c2373131HoK.b.length;
            for (int i2 = 0; i2 < length; i2++) {
                C2373161HoN c2373161HoN = c2373131HoK.LJII(i2).LIZIZ;
                int length2 = c2373161HoN.b.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    c2373161HoN.LJI(i3).LIZ(c2373651HpA);
                }
            }
            c2373131HoK.d = c2373651HpA.LIZ;
        }
        final int i4 = c2373131HoK.d;
        C2373131HoK c2373131HoK2 = c2373721HpH.LIZ;
        C2373731HpI c2373731HpI = new C2373731HpI() { // from class: X.1HpB
            @Override // X.InterfaceC2373711HpG
            public final void LIZJ(C2373631Hp8 c2373631Hp8) {
                boolean z;
                if (c2373631Hp8.a.LIZ == 3) {
                    int i5 = ((AbstractC2374641Hql) c2373631Hp8.e).a;
                    boolean[] zArr2 = zArr;
                    if (zArr2[0] && (i4 - i) + i5 == c2373631Hp8.c.a) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zArr2[0] = z;
                }
            }
        };
        int length3 = c2373131HoK2.b.length;
        for (int i5 = 0; i5 < length3; i5++) {
            C2373161HoN c2373161HoN2 = c2373131HoK2.LJII(i5).LIZIZ;
            int length4 = c2373161HoN2.b.length;
            for (int i6 = 0; i6 < length4; i6++) {
                c2373161HoN2.LJI(i6).LIZ(c2373731HpI);
            }
        }
        this.LJIIIIZZ = zArr[0];
        C2373131HoK c2373131HoK3 = c2373721HpH.LIZ;
        Object[] objArr = c2373131HoK3.b;
        int length5 = objArr.length * 3;
        int length6 = objArr.length;
        int length7 = 0;
        for (int i7 = 0; i7 < length6; i7++) {
            C2373141HoL c2373141HoL = (C2373141HoL) c2373131HoK3.b[i7];
            if (c2373141HoL != null) {
                length7 += c2373141HoL.LIZIZ.b.length;
            }
        }
        int i8 = length5 + length7;
        if (c2373131HoK3.d == -1) {
            C2373651HpA c2373651HpA2 = new C2373651HpA();
            int length8 = c2373131HoK3.b.length;
            for (int i9 = 0; i9 < length8; i9++) {
                C2373161HoN c2373161HoN3 = c2373131HoK3.LJII(i9).LIZIZ;
                int length9 = c2373161HoN3.b.length;
                for (int i10 = 0; i10 < length9; i10++) {
                    c2373161HoN3.LJI(i10).LIZ(c2373651HpA2);
                }
            }
            c2373131HoK3.d = c2373651HpA2.LIZ;
        }
        int i11 = c2373131HoK3.d + (this.LJIIIIZZ ? 0 : this.LJII);
        this.LJFF = i11;
        C2373241HoV c2373241HoV = new C2373241HoV(c2373751HpK, i8, length5, i11, i);
        this.LIZLLL = c2373241HoV;
        this.LJ = new C2373541Hoz(this, c2373241HoV);
    }
}
