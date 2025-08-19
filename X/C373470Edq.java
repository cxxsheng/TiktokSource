package X;

/* renamed from: X.0Edq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373470Edq {
    public final InterfaceC372210Ebo LIZ;
    public final C373460Edp LIZIZ = new C373460Edp();

    public C373470Edq(C392230FJi c392230FJi) {
        this.LIZ = c392230FJi;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(long r12, X.C392280FJn r14) {
        /*
            r11 = this;
            X.0Edp r7 = r11.LIZIZ
            int r5 = r14.d
            r4 = 1
            r10 = 1
            r3 = 0
        L7:
            if (r3 >= r5) goto L4d
            java.lang.Object r8 = r14.get(r3)
            X.0FK7 r8 = (X.C0FK7) r8
            if (r10 == 0) goto L3c
            X.0FLp<X.0Edo> r0 = r7.LIZ
            int r9 = r0.c
            if (r9 <= 0) goto L2b
            T[] r6 = r0.a
            r2 = 0
        L1a:
            r1 = r6[r2]
            r0 = r1
            X.0Edo r0 = (X.C373450Edo) r0
            X.0FK7 r0 = r0.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 != 0) goto L2c
            int r2 = r2 + 1
            if (r2 < r9) goto L1a
        L2b:
            r1 = 0
        L2c:
            X.0Edo r1 = (X.C373450Edo) r1
            if (r1 == 0) goto L3b
            r1.LJII = r4
            X.0Edv r0 = r1.LIZJ
            r0.LIZ(r12)
            r7 = r1
        L38:
            int r3 = r3 + 1
            goto L7
        L3b:
            r10 = 0
        L3c:
            X.0Edo r1 = new X.0Edo
            r1.<init>(r8)
            X.0Edv r0 = r1.LIZJ
            r0.LIZ(r12)
            X.0FLp<X.0Edo> r0 = r7.LIZ
            r0.LIZIZ(r1)
            r7 = r1
            goto L38
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C373470Edq.LIZ(long, X.0FJn):void");
    }

    public final boolean LIZIZ(C373500Edt c373500Edt, boolean z) {
        boolean z2;
        boolean z3;
        if (!this.LIZIZ.LIZ(c373500Edt.LIZ, this.LIZ, c373500Edt, z)) {
            return false;
        }
        C392820FLp<C373450Edo> c392820FLp = this.LIZIZ.LIZ;
        int i = c392820FLp.c;
        if (i > 0) {
            C373450Edo[] c373450EdoArr = c392820FLp.a;
            int i2 = 0;
            z2 = false;
            do {
                if (!c373450EdoArr[i2].LJFF(c373500Edt, z) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                i2++;
            } while (i2 < i);
        } else {
            z2 = false;
        }
        C373460Edp c373460Edp = this.LIZIZ;
        C392820FLp<C373450Edo> c392820FLp2 = c373460Edp.LIZ;
        int i3 = c392820FLp2.c;
        if (i3 > 0) {
            C373450Edo[] c373450EdoArr2 = c392820FLp2.a;
            int i4 = 0;
            z3 = false;
            do {
                if (!c373450EdoArr2[i4].LJ(c373500Edt) && !z3) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                i4++;
            } while (i4 < i3);
        } else {
            z3 = false;
        }
        c373460Edp.LIZIZ(c373500Edt);
        if (!z3 && !z2) {
            return false;
        }
        return true;
    }
}
