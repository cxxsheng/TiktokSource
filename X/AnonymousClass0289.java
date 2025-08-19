package X;

/* renamed from: X.0289, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0289 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r3 = "mega_object"
            r5 = 0
            android.net.Uri r2 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L27
            boolean r0 = r2.isHierarchical()     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L1c
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)     // Catch: java.lang.Throwable -> L27
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L1c
            goto L1d
        L1c:
            r1 = 0
        L1d:
            if (r1 != 0) goto L20
            r2 = r5
        L20:
            if (r2 == 0) goto L26
            java.lang.String r5 = r2.getQueryParameter(r3)     // Catch: java.lang.Throwable -> L27
        L26:
            return r5
        L27:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.anc.ut.pur.ecv6"
            java.lang.String r2 = "gqpar1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto L4d
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "ECVideoPurchaseBuild"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r1 = r1.tag(r0)
            java.lang.String r0 = "String.getQueryParameter"
            r1.e(r0, r2)
        L4d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0289.LIZ(java.lang.String):java.lang.String");
    }
}
