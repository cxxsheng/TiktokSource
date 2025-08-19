package X;

/* renamed from: X.0EkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377420EkD {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <V> X.C378090ElI<V> LIZ(X.C377670Ekc<V> r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r4.LIZJ()
            if (r0 == 0) goto L58
            V r0 = r4.LIZ     // Catch: java.lang.Throwable -> L15
            X.0ElI r3 = X.C377370Ek8.LIZIZ(r0)     // Catch: java.lang.Throwable -> L15
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L15
            goto L33
        L15:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.localize.com.ext5.LocalizeResultExtensionsKt"
            java.lang.String r2 = "toLocalizeResult"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L29
            java.lang.String r0 = ""
        L29:
            com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils.LIZLLL(r0)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L33:
            boolean r1 = kotlin.Result.m1872isFailureimpl(r3)
            r0 = 0
            if (r1 != 0) goto L3b
            r0 = r3
        L3b:
            X.0ElI r0 = (X.C378090ElI) r0
            if (r0 != 0) goto L76
            com.ss.android.ugc.aweme.localize.storage.model.LocalizeException r2 = new com.ss.android.ugc.aweme.localize.storage.model.LocalizeException
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r3)
            if (r0 == 0) goto L4d
            java.lang.String r1 = r0.getMessage()
            if (r1 != 0) goto L4f
        L4d:
            java.lang.String r1 = "unknown"
        L4f:
            r0 = -1
            r2.<init>(r1, r0)
            X.0ElI r0 = X.C377370Ek8.LIZ(r2)
            return r0
        L58:
            com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException r0 = r4.LIZIZ
            if (r0 == 0) goto L68
            int r1 = r0.getErrorCode()
            if (r1 > 0) goto L79
            r0 = -2
            if (r1 == r0) goto L79
            r0 = -1
            if (r1 == r0) goto L77
        L68:
            r2 = 7
        L69:
            com.ss.android.ugc.aweme.localize.storage.model.LocalizeException r1 = new com.ss.android.ugc.aweme.localize.storage.model.LocalizeException
            java.lang.String r0 = r4.LIZIZ()
            r1.<init>(r0, r2)
            X.0ElI r0 = X.C377370Ek8.LIZ(r1)
        L76:
            return r0
        L77:
            r2 = 5
            goto L69
        L79:
            r2 = 6
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C377420EkD.LIZ(X.0Ekc):X.0ElI");
    }
}
