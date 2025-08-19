package X;

/* renamed from: X.0Xcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856870Xcg {
    public static C856880Xch LIZ;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Xch] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            X.0Xch r0 = new X.0Xch
            r0.<init>()
            X.C856870Xcg.LIZ = r0
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r1 = r0.toString()
            X.0Xch r0 = X.C856870Xcg.LIZ
            if (r0 == 0) goto L16
            r0.LIZ(r1)
        L16:
            X.0Xch r1 = X.C856870Xcg.LIZ
            if (r1 == 0) goto L26
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            java.lang.String r0 = X.C0WTN.LIZ(r0)
            r1.LIZIZ(r0)
        L26:
            com.bytedance.qss.logger.LLog r0 = com.bytedance.qss.logger.LLog.LJ
            X.0Xch r3 = X.C856870Xcg.LIZ
            r0.getClass()
            boolean r0 = com.bytedance.qss.logger.LLog.LIZIZ
            if (r0 == 0) goto Lc8
            X.0Xcf r2 = com.bytedance.qss.logger.LLog.LIZJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "QSS_"
            r1.append(r0)
            java.lang.String r0 = "Session"
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.google.gson.Gson r0 = com.bytedance.qss.logger.LLog.LIZ
            java.lang.String r4 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r3)
            r2.getClass()
            r5 = 0
            if (r4 == 0) goto L77
            java.lang.String r0 = "{"
            r3 = 0
            r2 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r0, r5, r2, r3)     // Catch: org.json.JSONException -> L7c
            r1 = 4
            if (r0 == 0) goto L65
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L7c
            r0.<init>(r4)     // Catch: org.json.JSONException -> L7c
            java.lang.String r4 = r0.toString(r1)     // Catch: org.json.JSONException -> L7c
            goto L7a
        L65:
            java.lang.String r0 = "["
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r0, r5, r2, r3)     // Catch: org.json.JSONException -> L7c
            if (r0 == 0) goto L7c
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: org.json.JSONException -> L7c
            r0.<init>(r4)     // Catch: org.json.JSONException -> L7c
            java.lang.String r4 = r0.toString(r1)     // Catch: org.json.JSONException -> L7c
            goto L7a
        L77:
            java.lang.String r4 = ""
            goto L7c
        L7a:
            if (r4 == 0) goto L77
        L7c:
            com.bytedance.qss.logger.LLog r0 = com.bytedance.qss.logger.LLog.LJ
            r0.getClass()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "start a new session:"
            r2.<init>(r0)
            java.lang.String r1 = com.bytedance.qss.logger.LLog.LIZLLL
            r2.append(r1)
            r2.append(r4)
            java.lang.String r3 = r2.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Lc3
            r0 = 1
            java.lang.String[] r4 = new java.lang.String[r0]
            java.lang.String r0 = "LINE_SEPARATOR"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            r4[r5] = r1
            r7 = 6
            r8 = 0
            r6 = r5
            java.util.List r1 = kotlin.text.StringsKt.split$default(r3, r4, r5, r6, r7, r8)
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.Object[] r0 = r1.toArray(r0)
            if (r0 == 0) goto Lbb
            java.lang.String[] r0 = (java.lang.String[]) r0
            int r0 = r0.length
        Lb6:
            if (r5 >= r0) goto Lc3
            int r5 = r5 + 1
            goto Lb6
        Lbb:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T>"
            r1.<init>(r0)
            throw r1
        Lc3:
            com.bytedance.qss.logger.LLog r0 = com.bytedance.qss.logger.LLog.LJ
            r0.getClass()
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C856870Xcg.LIZ():void");
    }
}
