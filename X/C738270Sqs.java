package X;

/* renamed from: X.0Sqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738270Sqs {
    /* JADX WARN: Removed duplicated region for block: B:5:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(org.json.JSONArray r4, org.json.JSONObject r5) throws org.json.JSONException {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r2 = "text"
            r3 = 0
            if (r4 == 0) goto Lc
            r0 = 0
            goto Le
        Lc:
            r1 = r3
            goto L1a
        Le:
            org.json.JSONObject r1 = r4.optJSONObject(r0)     // Catch: java.lang.Exception -> L44
            if (r1 == 0) goto Lc
            java.lang.String r0 = ""
            java.lang.String r1 = r1.optString(r2, r0)     // Catch: java.lang.Exception -> L44
        L1a:
            java.lang.String r0 = "LUNA_KRC_SPECIAL_TAG"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L44
            if (r0 == 0) goto L57
            r0 = 1
            org.json.JSONObject r0 = r4.optJSONObject(r0)     // Catch: java.lang.Exception -> L44
            if (r0 == 0) goto L3e
            java.lang.String r2 = r0.optString(r2)     // Catch: java.lang.Exception -> L44
            if (r2 == 0) goto L3e
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L44
            r1.<init>()     // Catch: java.lang.Exception -> L44
            java.lang.String r0 = "rawContent"
            r1.put(r0, r2)     // Catch: java.lang.Exception -> L44
            java.lang.String r0 = "krcContent"
            r5.put(r0, r1)     // Catch: java.lang.Exception -> L44
        L3e:
            java.lang.String r0 = "content"
            r5.put(r0, r3)     // Catch: java.lang.Exception -> L44
            return
        L44:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.so.mu.lyr4"
            java.lang.String r2 = "conlunkrclyr1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment r0 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZ
            java.lang.String r0 = "get krc in lyricFetchHelper failed"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C738270Sqs.LIZ(org.json.JSONArray, org.json.JSONObject):void");
    }
}
