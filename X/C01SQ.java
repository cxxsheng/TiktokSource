package X;

/* renamed from: X.01SQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01SQ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r7) {
        /*
            java.lang.String r6 = "substring(...)"
            r3 = 1
            r4 = 0
            if (r7 == 0) goto Lf
            int r0 = r7.length()     // Catch: java.lang.Exception -> L74
            if (r0 == 0) goto Lf
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            if (r0 == 0) goto L13
            return r7
        L13:
            java.lang.String r2 = "#"
            r1 = 0
            r0 = 2
            boolean r2 = kotlin.text.StringsKt.startsWith$default(r7, r2, r4, r0, r1)     // Catch: java.lang.Exception -> L74
            if (r2 == 0) goto L24
            int r1 = r7.length()     // Catch: java.lang.Exception -> L74
            r0 = 7
            if (r1 <= r0) goto L73
        L24:
            int r1 = r7.length()     // Catch: java.lang.Exception -> L74
            r0 = 6
            if (r1 <= r0) goto L73
            if (r2 != 0) goto L2e
            r3 = 0
        L2e:
            int r0 = r7.length()     // Catch: java.lang.Exception -> L74
            int r2 = r3 + 8
            if (r0 == r2) goto L37
            return r7
        L37:
            int r0 = r3 + 2
            java.lang.String r5 = r7.substring(r3, r0)     // Catch: java.lang.Exception -> L74
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)     // Catch: java.lang.Exception -> L74
            int r1 = r3 + 4
            java.lang.String r4 = r7.substring(r0, r1)     // Catch: java.lang.Exception -> L74
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r6)     // Catch: java.lang.Exception -> L74
            int r0 = r3 + 6
            java.lang.String r3 = r7.substring(r1, r0)     // Catch: java.lang.Exception -> L74
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r6)     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = r7.substring(r0, r2)     // Catch: java.lang.Exception -> L74
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6)     // Catch: java.lang.Exception -> L74
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L74
            r0 = 35
            r1.append(r0)     // Catch: java.lang.Exception -> L74
            r1.append(r2)     // Catch: java.lang.Exception -> L74
            r1.append(r5)     // Catch: java.lang.Exception -> L74
            r1.append(r4)     // Catch: java.lang.Exception -> L74
            r1.append(r3)     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L74
            return r0
        L73:
            return r7
        L74:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.ma.ho.t.ColorUtils"
            java.lang.String r2 = "rgbAToArgb"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C01SQ.LIZ(java.lang.String):java.lang.String");
    }
}
