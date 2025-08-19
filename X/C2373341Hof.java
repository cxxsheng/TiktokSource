package X;

/* renamed from: X.1Hof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373341Hof extends C2372961Ho3 {
    public final int c;

    public final int LJI() {
        int length = this.b.length;
        if (length == 0) {
            return 0;
        }
        AbstractC2373351Hog abstractC2373351Hog = (AbstractC2373351Hog) LIZLLL(length - 1);
        return abstractC2373351Hog.LJ() + abstractC2373351Hog.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.C2373391Hok r15) throws java.io.IOException {
        /*
            r14 = this;
            int r8 = r15.LIZJ
            java.lang.Object[] r0 = r14.b
            int r9 = r0.length
            boolean r0 = r15.LIZLLL()
            r7 = 0
            if (r0 == 0) goto L98
            boolean r10 = r15.LIZLLL
            r6 = 0
        Lf:
            if (r6 >= r9) goto L98
            java.lang.Object r2 = r14.LIZLLL(r6)
            X.1Hog r2 = (X.AbstractC2373351Hog) r2
            int r0 = r2.LIZIZ()
            int r5 = r0 * 2
            java.lang.String r4 = ""
            if (r5 != 0) goto L23
            if (r10 == 0) goto L86
        L23:
            int r3 = r15.LJI
            int r0 = r3 * 2
            int r1 = r0 + 8
            int r0 = r3 / 2
            int r1 = r1 + r0
            int r13 = r15.LJFF
            int r13 = r13 - r1
            java.lang.String r11 = r2.LJI()
            if (r11 == 0) goto L89
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "  "
            r1.append(r0)
            java.lang.String r0 = r2.LJFF()
            r1.append(r0)
            java.lang.String r0 = ": "
            r1.append(r0)
            java.lang.String r12 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r3 = r12.length()
            if (r13 != 0) goto L78
            int r13 = r11.length()
        L58:
            int r1 = r12.length()
            int r0 = r11.length()
            java.io.StringWriter r2 = new java.io.StringWriter
            int r1 = r1 + r0
            int r0 = r1 * 3
            r2.<init>(r0)
            X.0jEi r1 = new X.0jEi
            r1.<init>(r2, r3, r13, r4)
            X.0izv r0 = r1.LJ     // Catch: java.io.IOException -> L8f
            r0.write(r12)     // Catch: java.io.IOException -> L8f
            X.0izv r0 = r1.LJFF     // Catch: java.io.IOException -> L8f
            r0.write(r11)     // Catch: java.io.IOException -> L8f
            goto L7a
        L78:
            int r13 = r13 - r3
            goto L58
        L7a:
            r1.LIZIZ()
            java.lang.String r0 = r2.toString()
            if (r0 == 0) goto L89
            r15.LIZIZ(r5, r0)
        L86:
            int r6 = r6 + 1
            goto Lf
        L89:
            if (r5 == 0) goto L86
            r15.LIZIZ(r5, r4)
            goto L86
        L8f:
            r2 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "shouldn't happen"
            r1.<init>(r0, r2)
            throw r1
        L98:
            if (r7 >= r9) goto Lbc
            java.lang.Object r3 = r14.LIZLLL(r7)
            X.1Hog r3 = (X.AbstractC2373351Hog) r3
            r3.LJIIL(r15)     // Catch: java.lang.RuntimeException -> La6
            int r7 = r7 + 1
            goto L98
        La6:
            r2 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "...while writing "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.android.dex.util.ExceptionWithContext r0 = com.android.dex.util.ExceptionWithContext.withContext(r2, r0)
            throw r0
        Lbc:
            int r0 = r15.LIZJ
            int r0 = r0 - r8
            int r3 = r0 / 2
            int r0 = r14.LJI()
            if (r3 != r0) goto Lc8
            return
        Lc8:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "write length mismatch; expected "
            r1.append(r0)
            int r0 = r14.LJI()
            r1.append(r0)
            java.lang.String r0 = " but actually wrote "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2373341Hof.LJII(X.1Hok):void");
    }

    public C2373341Hof(int i, int i2) {
        super(i);
        this.c = i2;
    }
}
