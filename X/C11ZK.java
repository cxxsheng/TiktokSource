package X;

/* renamed from: X.11ZK, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11ZK {
    public static final String LIZ = C11ZK.class.getSimpleName();

    /* JADX WARN: Removed duplicated region for block: B:14:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.socialbase.downloader.model.HttpHeader LIZIZ(X.C11XA r8) {
        /*
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            X.11UI r0 = r8.LIZ
            org.json.JSONObject r1 = r0.LJIIIZ
            java.lang.String r5 = "click_id_nature_success"
            r4 = 0
            if (r1 == 0) goto L65
            java.lang.String r7 = X.C11ZK.LIZ
            java.lang.String r6 = "insertClickIdNature"
            java.lang.String r0 = "尝试从extra中获取click_id"
            X.C11W1.LJ(r7, r6, r0)
            java.lang.String r0 = "clickid"
            java.lang.String r2 = r1.optString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L5c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "从extra中获取成功, click_id为"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C11W1.LJ(r7, r6, r0)
            r1 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            X.C11ZL.LJJIIJ(r3, r5, r0)
            java.lang.String r0 = "click_id_nature"
            X.C11ZL.LJJIIJ(r3, r0, r2)
        L43:
            com.bytedance.android.gamecp.download.event.AdEventHandler r0 = X.C19531211Mt.LIZ
            r0.getClass()
            java.lang.String r0 = "download_click_id_nature"
            com.bytedance.android.gamecp.download.event.AdEventHandler.LJIILJJIL(r4, r8, r0, r3)
            java.lang.String r0 = "bdal_download_click_id_nature_insert"
            com.bytedance.android.gamecp.download.event.AdEventHandler.LJIILLIIL(r8, r0, r3)
            if (r1 == 0) goto L71
            com.ss.android.socialbase.downloader.model.HttpHeader r1 = new com.ss.android.socialbase.downloader.model.HttpHeader
            java.lang.String r0 = "clickid-nature"
            r1.<init>(r0, r2)
            return r1
        L5c:
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C11ZL.LJJIIJ(r3, r5, r0)
            goto L6f
        L65:
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C11ZL.LJJIIJ(r3, r5, r0)
            java.lang.String r2 = ""
        L6f:
            r1 = 0
            goto L43
        L71:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11ZK.LIZIZ(X.11XA):com.ss.android.socialbase.downloader.model.HttpHeader");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.socialbase.downloader.model.HttpHeader LIZ(X.C11XA r12) {
        /*
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            X.11UI r0 = r12.LIZ
            java.lang.String r0 = r0.LJ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = "clickid"
            r11 = 0
            java.lang.String r7 = "click_id_success"
            r4 = 0
            if (r0 != 0) goto L78
            java.lang.String r8 = X.C11ZK.LIZ
            java.lang.String r6 = "insertClickId"
            java.lang.String r0 = "尝试从log_extra中获取click_id"
            X.C11W1.LJ(r8, r6, r0)
            X.11UI r0 = r12.LIZ
            java.lang.String r1 = r0.LJ
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> L32
            if (r0 != 0) goto L47
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L32
            r0.<init>(r1)     // Catch: org.json.JSONException -> L32
            java.lang.String r5 = r0.optString(r2)     // Catch: org.json.JSONException -> L32
            goto L48
        L32:
            r10 = move-exception
            java.lang.String r9 = "org/json/JSONException"
            java.lang.String r5 = "1"
            java.lang.String r1 = "c.b.a.g.do.add1.DownloadInsideHelper"
            java.lang.String r0 = "getClickIdHeaderFromLogExtra"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r1, r0, r9, r5)
            X.11UJ r1 = X.C11XO.LIZJ()
            java.lang.String r0 = "parseLogExtra Error"
            r1.monitorException(r10, r0)
        L47:
            r5 = r11
        L48:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L6f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "从log_extra中获取成功, click_id为"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C11W1.LJ(r8, r6, r0)
            r1 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            X.C11ZL.LJJIIJ(r3, r7, r0)
            java.lang.String r0 = "click_id"
            X.C11ZL.LJJIIJ(r3, r0, r5)
            goto L83
        L6f:
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C11ZL.LJJIIJ(r3, r7, r0)
            goto L82
        L78:
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C11ZL.LJJIIJ(r3, r7, r0)
            java.lang.String r5 = ""
        L82:
            r1 = 0
        L83:
            com.bytedance.android.gamecp.download.event.AdEventHandler r0 = X.C19531211Mt.LIZ
            r0.getClass()
            java.lang.String r0 = "download_click_id"
            com.bytedance.android.gamecp.download.event.AdEventHandler.LJIILJJIL(r4, r12, r0, r3)
            java.lang.String r0 = "bdal_download_click_id_insert"
            com.bytedance.android.gamecp.download.event.AdEventHandler.LJIILLIIL(r12, r0, r3)
            if (r1 == 0) goto L9a
            com.ss.android.socialbase.downloader.model.HttpHeader r0 = new com.ss.android.socialbase.downloader.model.HttpHeader
            r0.<init>(r2, r5)
            return r0
        L9a:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11ZK.LIZ(X.11XA):com.ss.android.socialbase.downloader.model.HttpHeader");
    }
}
