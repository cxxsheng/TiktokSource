package X;

/* renamed from: X.02Gi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C602102Gi {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0081 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:3:0x000e, B:5:0x001e, B:7:0x0038, B:8:0x003e, B:11:0x005f, B:16:0x006a, B:19:0x0089, B:18:0x0081), top: B:24:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r8) {
        /*
            java.lang.String r3 = "url"
            java.lang.String r6 = "surl"
            java.lang.String r4 = "1"
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.net.Uri r7 = android.net.Uri.parse(r8)     // Catch: java.lang.Exception -> L8d
            java.lang.String r1 = r7.getHost()     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = "flower"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L7f
            android.net.Uri r0 = android.net.Uri.parse(r8)     // Catch: java.lang.Exception -> L8d
            android.net.Uri$Builder r5 = r0.buildUpon()     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = "polaris"
            r5.authority(r0)     // Catch: java.lang.Exception -> L8d
            java.lang.String r1 = r7.getScheme()     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = "aweme"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L3e
            java.lang.String r0 = "sslocal"
            r5.scheme(r0)     // Catch: java.lang.Exception -> L8d
        L3e:
            java.lang.String r0 = "is_from_flower_to_ug_key"
            r5.appendQueryParameter(r0, r4)     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = "use_bullet_container"
            r5.appendQueryParameter(r0, r4)     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = "use_xbridge3"
            r5.appendQueryParameter(r0, r4)     // Catch: java.lang.Exception -> L8d
            java.lang.String r2 = r7.getQueryParameter(r6)     // Catch: java.lang.Exception -> L8d
            java.lang.String r1 = r7.getQueryParameter(r3)     // Catch: java.lang.Exception -> L8d
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r1)     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L81
            if (r2 == 0) goto L67
            int r0 = r2.length()     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L67
            r0 = 0
            goto L68
        L67:
            r0 = 1
        L68:
            if (r0 == 0) goto L81
            r5.appendQueryParameter(r6, r1)     // Catch: java.lang.Exception -> L8d
            android.net.Uri r1 = r5.build()     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L8d
            android.net.Uri r0 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.removeQueryParameterSafely(r1, r3)     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L8d
            goto L89
        L7f:
            r0 = r8
            goto L89
        L81:
            android.net.Uri r0 = r5.build()     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L8d
        L89:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L8d
            return r0
        L8d:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.s.a.u.cam.ut.flo11"
            java.lang.String r0 = "con1flo2sctugsc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C602102Gi.LIZ(java.lang.String):java.lang.String");
    }
}
