package X;

/* renamed from: X.07x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2069907x0 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r7) {
        /*
            r6 = 0
            r5 = 0
            if (r7 == 0) goto L2a
            android.net.Uri r1 = android.net.Uri.parse(r7)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L2a
            java.lang.String r0 = "channel"
            java.lang.String r2 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L34
            java.lang.String r0 = "bundle"
            java.lang.String r1 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L34
            java.lang.String r0 = "aweme_poi_lynx_poi_ugc"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L28
            java.lang.String r0 = "nps_survey_card/template.js"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L28
            r0 = 1
            goto L2c
        L28:
            r0 = 0
            goto L2c
        L2a:
            r1 = r5
            goto L30
        L2c:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L34
        L30:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L34
            goto L47
        L34:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.u.uti.poi177"
            java.lang.String r2 = "isugnpscarv1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L47:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L4e
            r5 = r1
        L4e:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            if (r5 == 0) goto L56
            boolean r6 = r5.booleanValue()
        L56:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2069907x0.LIZ(java.lang.String):boolean");
    }
}
