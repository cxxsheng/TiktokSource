package X;

/* renamed from: X.0R9L, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R9L {
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<java.lang.Boolean, java.lang.String> LIZ(X.C0R8G r10) {
        /*
            java.lang.String r4 = "mkdirs failed "
            java.lang.String r3 = "parentFile is null, "
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            android.graphics.Bitmap r0 = r10.LIZLLL
            r9 = 1
            if (r0 == 0) goto L61
            boolean r0 = r0.isRecycled()
            if (r0 != 0) goto L61
            r8 = 1
        L1a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "bitmapValid: "
            r1.<init>(r0)
            r1.append(r8)
            java.lang.String r0 = r1.toString()
            r7.append(r0)
            int r0 = r10.LIZ
            if (r0 <= 0) goto L5f
            int r0 = r10.LIZIZ
            if (r0 <= 0) goto L5f
            r6 = 1
        L34:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "bitmapResolutionValid: "
            r1.<init>(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
            r7.append(r0)
            com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r1 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE
            java.lang.String r0 = r10.LIZJ
            boolean r5 = r1.isNotNullOrEmpty(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "pathValid: "
            r1.<init>(r0)
            r1.append(r5)
            java.lang.String r0 = r1.toString()
            r7.append(r0)
            goto L63
        L5f:
            r6 = 0
            goto L34
        L61:
            r8 = 0
            goto L1a
        L63:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> La4
            java.lang.String r0 = r10.LIZJ     // Catch: java.lang.Exception -> La4
            r1.<init>(r0)     // Catch: java.lang.Exception -> La4
            java.io.File r2 = r1.getParentFile()     // Catch: java.lang.Exception -> La4
            if (r2 == 0) goto L92
            boolean r0 = r2.exists()     // Catch: java.lang.Exception -> La4
            if (r0 != 0) goto L90
            boolean r3 = r2.mkdirs()     // Catch: java.lang.Exception -> La4
            if (r3 != 0) goto Lcf
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La4
            r1.<init>(r4)     // Catch: java.lang.Exception -> La4
            java.lang.String r0 = r2.getAbsolutePath()     // Catch: java.lang.Exception -> La4
            r1.append(r0)     // Catch: java.lang.Exception -> La4
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> La4
            r7.append(r0)     // Catch: java.lang.Exception -> La4
            goto Lcf
        L90:
            r3 = 1
            goto Lcf
        L92:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La4
            r1.<init>(r3)     // Catch: java.lang.Exception -> La4
            java.lang.String r0 = r10.LIZJ     // Catch: java.lang.Exception -> La4
            r1.append(r0)     // Catch: java.lang.Exception -> La4
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> La4
            r7.append(r0)     // Catch: java.lang.Exception -> La4
            goto Lce
        La4:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pho.ju.tas.sav17"
            java.lang.String r2 = "chval"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "mkdirs: "
            r1.<init>(r0)
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto Lc4
            java.lang.String r0 = r4.toString()
        Lc4:
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r7.append(r0)
        Lce:
            r3 = 0
        Lcf:
            kotlin.Pair r2 = new kotlin.Pair
            if (r8 == 0) goto Le5
            if (r6 == 0) goto Le5
            if (r5 == 0) goto Le5
            if (r3 == 0) goto Le5
        Ld9:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r9)
            java.lang.String r0 = r7.toString()
            r2.<init>(r1, r0)
            return r2
        Le5:
            r9 = 0
            goto Ld9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0R9L.LIZ(X.0R8G):kotlin.Pair");
    }
}
