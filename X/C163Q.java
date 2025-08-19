package X;

/* renamed from: X.163Q, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163Q {
    public static final C163Q LIZ = new C163Q();

    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.bytedance.router.RouteIntent r5) throws org.json.JSONException {
        /*
            if (r5 == 0) goto L29
            android.content.Intent r1 = r5.getExtra()
            if (r1 == 0) goto L29
            java.lang.String r0 = "ditom_extra_biz_params"
            java.lang.String r2 = r1.getStringExtra(r0)
            if (r2 == 0) goto L29
            int r0 = r2.length()
            if (r0 <= 0) goto L1e
            r0 = 1
        L17:
            r5 = 0
            if (r0 != 0) goto L1b
            r2 = r5
        L1b:
            if (r2 == 0) goto L29
            goto L20
        L1e:
            r0 = 0
            goto L17
        L20:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2f
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L2f
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2f
            goto L42
        L29:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            goto L4d
        L2f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.col.int2.poi108"
            java.lang.String r2 = "budit2exbizp"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L42:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L49
            r5 = r1
        L49:
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            if (r5 == 0) goto L29
        L4d:
            X.163V r0 = X.C163V.LIZ
            r0.getClass()
            X.163U r0 = X.C163V.LIZIZ
            int r1 = r0.LJ()
            java.lang.String r0 = "preload_card_count"
            r5.put(r0, r1)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r5)
            if (r0 != 0) goto L65
            java.lang.String r0 = ""
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C163Q.LIZ(com.bytedance.router.RouteIntent):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0296  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle LIZIZ(com.bytedance.router.RouteIntent r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 733
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C163Q.LIZIZ(com.bytedance.router.RouteIntent):android.os.Bundle");
    }
}
