package X;

/* renamed from: X.02AC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AC {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0063, code lost:
    
        if (r1 != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0065, code lost:
    
        r2 = r5.length;
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
    
        if (r1 >= r2) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006f, code lost:
    
        if (java.lang.Integer.parseInt(r5[r1]) <= 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0072, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        r1 = r6.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
    
        if (r4 >= r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (java.lang.Integer.parseInt(r6[r4]) <= 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0082, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(java.lang.String r18, java.lang.String r19) {
        /*
            java.lang.String r2 = "."
            java.lang.String r0 = "version1"
            r8 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "version2"
            r14 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r14)
            r10 = 0
            if (r0 == 0) goto L1a
            return r10
        L1a:
            r7 = -1
            java.lang.String[] r9 = new java.lang.String[]{r2}     // Catch: java.lang.Exception -> L8c
            r12 = 6
            r13 = 0
            r11 = r10
            java.util.List r1 = kotlin.text.StringsKt.split$default(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L8c
            java.lang.String[] r0 = new java.lang.String[r10]     // Catch: java.lang.Exception -> L8c
            java.lang.Object[] r5 = r1.toArray(r0)     // Catch: java.lang.Exception -> L8c
            java.lang.String[] r5 = (java.lang.String[]) r5     // Catch: java.lang.Exception -> L8c
            java.lang.String[] r15 = new java.lang.String[]{r2}     // Catch: java.lang.Exception -> L8c
            r16 = r10
            r17 = r10
            r18 = r12
            r19 = r13
            java.util.List r1 = kotlin.text.StringsKt.split$default(r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Exception -> L8c
            java.lang.String[] r0 = new java.lang.String[r10]     // Catch: java.lang.Exception -> L8c
            java.lang.Object[] r6 = r1.toArray(r0)     // Catch: java.lang.Exception -> L8c
            java.lang.String[] r6 = (java.lang.String[]) r6     // Catch: java.lang.Exception -> L8c
            int r1 = r5.length     // Catch: java.lang.Exception -> L8c
            int r0 = r6.length     // Catch: java.lang.Exception -> L8c
            int r2 = java.lang.Math.min(r1, r0)     // Catch: java.lang.Exception -> L8c
            r4 = 0
            r1 = 0
        L4e:
            if (r4 >= r2) goto L62
            r0 = r5[r4]     // Catch: java.lang.Exception -> L8c
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L8c
            r0 = r6[r4]     // Catch: java.lang.Exception -> L8c
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L8c
            int r1 = r1 - r0
            if (r1 != 0) goto L86
            int r4 = r4 + 1
            goto L4e
        L62:
            r3 = 1
            if (r1 != 0) goto L86
            int r2 = r5.length     // Catch: java.lang.Exception -> L8c
            r1 = r4
        L67:
            if (r1 >= r2) goto L76
            r0 = r5[r1]     // Catch: java.lang.Exception -> L8c
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L8c
            if (r0 <= 0) goto L72
            goto L75
        L72:
            int r1 = r1 + 1
            goto L67
        L75:
            return r3
        L76:
            int r1 = r6.length     // Catch: java.lang.Exception -> L8c
        L77:
            if (r4 >= r1) goto L89
            r0 = r6[r4]     // Catch: java.lang.Exception -> L8c
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L8c
            if (r0 <= 0) goto L82
            goto L85
        L82:
            int r4 = r4 + 1
            goto L77
        L85:
            return r7
        L86:
            if (r1 <= 0) goto L8a
            r10 = 1
        L89:
            return r10
        L8a:
            r10 = -1
            return r10
        L8c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sma5.ver21"
            java.lang.String r2 = "com13ve"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02AC.LIZ(java.lang.String, java.lang.String):int");
    }
}
