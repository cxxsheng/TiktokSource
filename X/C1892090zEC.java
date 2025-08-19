package X;

/* renamed from: X.0zEC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892090zEC implements InterfaceC1888640z8d {
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c8 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:18:0x0048, B:20:0x0052, B:22:0x0058, B:25:0x005f, B:28:0x006b, B:30:0x0071, B:32:0x0077, B:34:0x0081, B:35:0x0085, B:37:0x008b, B:39:0x0097, B:54:0x00c8, B:41:0x009d, B:43:0x00a3, B:45:0x00a7, B:47:0x00af, B:49:0x00b5, B:51:0x00bb, B:53:0x00c1), top: B:59:0x0048 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LIZ(android.net.Uri r12, java.lang.Object r13, java.util.Map<java.lang.String, java.lang.String> r14) {
        /*
            r11 = this;
            java.lang.String r5 = "c.s.a.u.aw.ima.ImageLoaderIniter"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Throwable"
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.image.experiment.ABFrescoRequestAddHeaderOpt.LIZIZ     // Catch: java.lang.Throwable -> L40
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L40
            X.0zED r1 = (X.C1892100zED) r1     // Catch: java.lang.Throwable -> L40
            if (r1 == 0) goto L46
            boolean r0 = r1.LIZ()     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L46
            java.util.Map r6 = r1.LIZIZ()     // Catch: java.lang.Throwable -> L40
            if (r6 == 0) goto L46
            int r0 = r6.size()     // Catch: java.lang.Throwable -> L40
            if (r0 <= 0) goto L46
            java.util.Set r0 = r6.keySet()     // Catch: java.lang.Throwable -> L40
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L40
        L2a:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L46
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L40
            java.lang.Object r0 = r6.get(r1)     // Catch: java.lang.Throwable -> L40
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L40
            r14.put(r1, r0)     // Catch: java.lang.Throwable -> L40
            goto L2a
        L40:
            r1 = move-exception
            java.lang.String r0 = "addCSRFHeader"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L46:
            if (r12 == 0) goto Ld6
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.image.experiment.ABFrescoRequestAddSecHeaderOpt.LIZIZ     // Catch: java.lang.Throwable -> Ld0
            java.lang.Object r8 = r0.getValue()     // Catch: java.lang.Throwable -> Ld0
            X.0zEE r8 = (X.C1892110zEE) r8     // Catch: java.lang.Throwable -> Ld0
            if (r8 == 0) goto Ld6
            boolean r0 = r8.LIZIZ()     // Catch: java.lang.Throwable -> Ld0
            if (r0 != 0) goto L5f
            boolean r0 = r8.LIZJ()     // Catch: java.lang.Throwable -> Ld0
            if (r0 != 0) goto L5f
            return r14
        L5f:
            boolean r0 = r8.LIZJ()     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r7 = "x-uc-bypass-token"
            java.lang.String r6 = "true"
            java.lang.String r2 = "X-SS-No-Cookie"
            if (r0 == 0) goto L9d
            java.util.List r1 = r8.LIZLLL()     // Catch: java.lang.Throwable -> Ld0
            if (r1 == 0) goto Lc8
            int r0 = r1.size()     // Catch: java.lang.Throwable -> Ld0
            if (r0 <= 0) goto Lc8
            java.lang.String r10 = r12.getHost()     // Catch: java.lang.Throwable -> Ld0
            boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> Ld0
            if (r0 != 0) goto Lc8
            java.util.Iterator r9 = r1.iterator()     // Catch: java.lang.Throwable -> Ld0
        L85:
            boolean r0 = r9.hasNext()     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto Lc8
            java.lang.Object r1 = r9.next()     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Ld0
            boolean r0 = r10.equals(r1)     // Catch: java.lang.Throwable -> Ld0
            if (r0 != 0) goto L9d
            boolean r0 = r10.endsWith(r1)     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto L85
        L9d:
            boolean r0 = r8.LIZIZ()     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto Ld6
            boolean r0 = r13 instanceof java.lang.String     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto Ld6
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Throwable -> Ld0
            boolean r0 = android.text.TextUtils.isEmpty(r13)     // Catch: java.lang.Throwable -> Ld0
            if (r0 != 0) goto Ld6
            java.util.List r1 = r8.LIZ()     // Catch: java.lang.Throwable -> Ld0
            if (r1 == 0) goto Ld6
            int r0 = r1.size()     // Catch: java.lang.Throwable -> Ld0
            if (r0 <= 0) goto Ld6
            boolean r0 = r1.contains(r13)     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto Ld6
            r14.put(r2, r6)     // Catch: java.lang.Throwable -> Ld0
            r14.put(r7, r4)     // Catch: java.lang.Throwable -> Ld0
            goto Lcf
        Lc8:
            r14.put(r2, r6)     // Catch: java.lang.Throwable -> Ld0
            r14.put(r7, r4)     // Catch: java.lang.Throwable -> Ld0
            goto L9d
        Lcf:
            return r14
        Ld0:
            r1 = move-exception
            java.lang.String r0 = "addSecHeader"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        Ld6:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1892090zEC.LIZ(android.net.Uri, java.lang.Object, java.util.Map):java.util.Map");
    }
}
