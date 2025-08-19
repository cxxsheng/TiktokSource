package X;

/* renamed from: X.0ctl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033740ctl {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(com.ss.android.ugc.aweme.search.model.SearchResultParam r13) throws org.json.JSONException {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "con1"
            java.lang.String r3 = "c.s.a.u.aw.d.com5.uti.pen8"
            r8 = 0
            if (r13 == 0) goto L1d
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r13.getSearchEnterParam()
            if (r0 == 0) goto L1d
            java.util.Map r9 = r0.getPendantParams()
        L15:
            if (r9 != 0) goto L1f
            java.lang.String r0 = "pendent params is null"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
            return r8
        L1d:
            r9 = r8
            goto L15
        L1f:
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            java.lang.String r2 = "task_type"
            java.lang.Object r1 = r9.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L38
            java.lang.String r0 = "task type is null"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
            return r8
        L38:
            r7.put(r2, r1)
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            java.util.Set r0 = r9.entrySet()     // Catch: java.lang.Exception -> Ld0
            java.util.Iterator r12 = r0.iterator()     // Catch: java.lang.Exception -> Ld0
        L48:
            boolean r0 = r12.hasNext()     // Catch: java.lang.Exception -> Ld0
            if (r0 == 0) goto L96
            java.lang.Object r11 = r12.next()     // Catch: java.lang.Exception -> Ld0
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11     // Catch: java.lang.Exception -> Ld0
            java.lang.Object r1 = r11.getKey()     // Catch: java.lang.Exception -> Ld0
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Ld0
            java.lang.Object r0 = r11.getValue()     // Catch: java.lang.Exception -> Ld0
            r10.put(r1, r0)     // Catch: java.lang.Exception -> Ld0
            java.lang.Object r0 = r11.getKey()     // Catch: java.lang.Exception -> Ld0
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Exception -> Ld0
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> Ld0
            if (r0 != 0) goto L79
            java.lang.Object r0 = r11.getValue()     // Catch: java.lang.Exception -> Ld0
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Exception -> Ld0
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> Ld0
            if (r0 == 0) goto L48
        L79:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld0
            r0.<init>()     // Catch: java.lang.Exception -> Ld0
            java.lang.String r9 = "pendant params is null, param.key: "
            java.lang.Object r2 = r11.getKey()     // Catch: java.lang.Exception -> Ld0
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> Ld0
            java.lang.String r1 = ", param.value: "
            java.lang.Object r0 = r11.getValue()     // Catch: java.lang.Exception -> Ld0
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> Ld0
            java.lang.String r0 = O.O.C(r9, r2, r1, r0)     // Catch: java.lang.Exception -> Ld0
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)     // Catch: java.lang.Exception -> Ld0
            goto L48
        L96:
            java.lang.String r0 = "task_request_params"
            r7.put(r0, r10)     // Catch: java.lang.Exception -> Ld0
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "page_name"
            if (r13 == 0) goto Lc8
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r13.getSearchEnterParam()     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto Lc8
            java.lang.String r0 = r0.getEnterSearchFrom()     // Catch: java.lang.Exception -> Lcb
        Lae:
            r2.put(r1, r0)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r1 = "source_page"
            if (r13 == 0) goto Lbf
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r13.getSearchEnterParam()     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto Lbf
            java.lang.String r8 = r0.getEnterFromSecond()     // Catch: java.lang.Exception -> Lcb
        Lbf:
            r2.put(r1, r8)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r0 = "log_extra"
            r7.put(r0, r2)     // Catch: java.lang.Exception -> Lcb
            goto Lca
        Lc8:
            r0 = r8
            goto Lae
        Lca:
            return r7
        Lcb:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            return r7
        Ld0:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1033740ctl.LIZ(com.ss.android.ugc.aweme.search.model.SearchResultParam):java.util.Map");
    }
}
