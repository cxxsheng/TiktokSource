package X;

/* renamed from: X.1EzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303591EzS {
    public static final C2303591EzS LIZ = new C2303591EzS();

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.btm.api.model.ErrInfo LIZ(final com.bytedance.android.btm.api.model.Event2CheckModel r12) {
        /*
            java.lang.String r7 = "bst_group_type"
            int r0 = r7.length()
            if (r0 != 0) goto Ld
            r0 = 1
        L9:
            r5 = 0
            if (r0 == 0) goto Lf
            return r5
        Ld:
            r0 = 0
            goto L9
        Lf:
            X.0bAu r2 = X.C967490bAu.LIZ
            r9 = r12
            org.json.JSONObject r1 = r9.getExt_json()
            if (r1 == 0) goto L53
            java.lang.String r0 = "btm"
            java.lang.String r1 = r1.optString(r0)
            java.lang.String r0 = "it.optString(\"btm\")"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
        L23:
            r2.getClass()
            java.lang.String r10 = X.C967490bAu.LIZIZ(r1)
            java.lang.String r11 = X.C967490bAu.LIZ(r10)
            org.json.JSONObject r0 = r9.getExt_json()
            java.lang.String r6 = "entrance_info"
            if (r0 == 0) goto Lc7
            X.1EzS r0 = X.C2303591EzS.LIZ
            r0.getClass()
            org.json.JSONObject r0 = r9.getExt_json()
            if (r0 == 0) goto Lcb
            org.json.JSONObject r8 = r0.optJSONObject(r6)
            if (r8 != 0) goto L7c
            java.lang.String r2 = r0.optString(r6)
            int r1 = r2.length()
            r0 = 5
            if (r1 < r0) goto Lcb
            goto L56
        L53:
            java.lang.String r1 = ""
            goto L23
        L56:
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L63
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L63
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L61
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L61
            goto L77
        L61:
            r4 = move-exception
            goto L65
        L63:
            r4 = move-exception
            r8 = r5
        L65:
            java.lang.String r3 = "c.b.a.eco.bc.tr.im.mon.EcomEventChecker"
            java.lang.String r2 = "getEntranceInfoJSON"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L77:
            kotlin.Result.m1865boximpl(r0)
            if (r8 == 0) goto Lcb
        L7c:
            java.lang.String r0 = r8.optString(r7)
            if (r0 == 0) goto L88
            int r0 = r0.length()
            if (r0 != 0) goto Lc7
        L88:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "no "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " in entranceInfo"
            r1.append(r0)
            java.lang.String r12 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r12 == 0) goto Lc7
        L9f:
            org.json.JSONObject r1 = r9.getExt_json()
            if (r1 == 0) goto Lc8
            java.lang.String r0 = "page_name"
            java.lang.String r8 = r1.optString(r0)
            if (r8 == 0) goto Lc8
        Lad:
            org.json.JSONObject r0 = r9.getExt_json()
            if (r0 == 0) goto Lb7
            java.lang.Object r5 = r0.opt(r6)
        Lb7:
            java.lang.String r1 = java.lang.String.valueOf(r5)
            com.bytedance.android.btm.api.model.ErrInfo r5 = new com.bytedance.android.btm.api.model.ErrInfo
            com.bytedance.android.ecom.bcm.track.impl.monitor.EcomEventChecker$generateErrInfo$1 r7 = new com.bytedance.android.ecom.bcm.track.impl.monitor.EcomEventChecker$generateErrInfo$1
            r7.<init>()
            r0 = 3008(0xbc0, float:4.215E-42)
            r5.<init>(r7, r0, r1, r12)
        Lc7:
            return r5
        Lc8:
            java.lang.String r8 = "null"
            goto Lad
        Lcb:
            java.lang.String r12 = "no entranceInfo"
            goto L9f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2303591EzS.LIZ(com.bytedance.android.btm.api.model.Event2CheckModel):com.bytedance.android.btm.api.model.ErrInfo");
    }
}
