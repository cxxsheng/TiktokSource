package X;

/* renamed from: X.1GPS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GPS {
    public static final /* synthetic */ int LJFF = 0;
    public volatile int LIZ;
    public volatile int LIZIZ;
    public volatile long LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0054 A[PHI: r3
      0x0054: PHI (r3v1 int) = (r3v0 int), (r3v3 int), (r3v3 int) binds: [B:24:0x0051, B:10:0x0017, B:12:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(X.C1GPR r8) {
        /*
            r7 = this;
            r6 = 0
            if (r8 == 0) goto L50
            X.0zv9 r0 = r8.LIZJ()
            if (r0 == 0) goto L50
            java.lang.Integer r0 = r0.LIZJ()
            if (r0 == 0) goto L50
            int r3 = r0.intValue()
        L13:
            X.0zv9 r0 = r8.LIZJ()
            if (r0 == 0) goto L54
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto L54
            int r2 = r0.intValue()
        L23:
            r1 = 1
            if (r3 <= 0) goto L56
            if (r2 <= 0) goto L56
            int r0 = r7.LIZIZ
            if (r0 < r3) goto L56
            long r4 = X.C1114080ezL.LIZ()
            long r0 = r7.LIZJ
            long r4 = r4 - r0
            int r0 = r2 * 3600
            long r2 = (long) r0
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 < 0) goto L4f
            r7.LIZ = r6
            r7.LIZIZ = r6
            r0 = 0
            r7.LIZJ = r0
            r7.LIZLLL = r6
            com.bytedance.keva.Keva r0 = X.C08CF.LIZ()
            r0.clear()
            r6 = 1
        L4f:
            return r6
        L50:
            r3 = 0
            if (r8 == 0) goto L54
            goto L13
        L54:
            r2 = 0
            goto L23
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GPS.LIZ(X.1GPR):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[PHI: r3
      0x006d: PHI (r3v1 int) = (r3v0 int), (r3v3 int), (r3v3 int) binds: [B:24:0x006a, B:10:0x0017, B:12:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.C1GPR r8) {
        /*
            r7 = this;
            r6 = 0
            if (r8 == 0) goto L69
            X.0zv9 r0 = r8.LIZJ()
            if (r0 == 0) goto L69
            java.lang.Integer r0 = r0.LIZLLL()
            if (r0 == 0) goto L69
            int r3 = r0.intValue()
        L13:
            X.0zv9 r0 = r8.LIZJ()
            if (r0 == 0) goto L6d
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L6d
            int r2 = r0.intValue()
        L23:
            r1 = 1
            if (r3 <= 0) goto L6f
            if (r2 <= 0) goto L6f
            int r0 = r7.LIZ
            if (r0 < r3) goto L6f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canShowByColdExitByTimes continuousInvalidNumber:"
            r1.append(r0)
            int r0 = r7.LIZ
            r1.append(r0)
            java.lang.String r0 = " ineffectiveDisplayTimes:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SocialGoldExitRules"
            X.C779860Ubl.LIZJ(r0, r1)
            long r4 = X.C1114080ezL.LIZ()
            long r0 = r7.LIZJ
            long r4 = r4 - r0
            int r0 = r2 * 3600
            long r2 = (long) r0
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 < 0) goto L68
            r7.LIZ = r6
            com.bytedance.keva.Keva r1 = X.C08CF.LIZ()
            java.lang.String r0 = "invalid_show_times_social_number"
            r1.erase(r0)
            r6 = 1
        L68:
            return r6
        L69:
            r3 = 0
            if (r8 == 0) goto L6d
            goto L13
        L6d:
            r2 = 0
            goto L23
        L6f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GPS.LIZIZ(X.1GPR):boolean");
    }
}
