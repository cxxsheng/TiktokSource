package X;

/* renamed from: X.0zeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908220zeD {
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(com.ss.android.ugc.aweme.poi.model.PoiBundle r7) {
        /*
            java.lang.String r5 = "search_id"
            java.lang.String r4 = "1"
            java.lang.String r0 = "poiBundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r2 = ""
            java.lang.String r1 = r7.searchParams     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto L1e
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L29
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = r0.optString(r5, r2)     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = "jsonSearchParams.optString(SEARCH_ID, \"\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> L29
            goto L21
        L1e:
            r0 = 0
            r3 = r2
            goto L23
        L21:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L27
        L23:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L27
            goto L3b
        L27:
            r6 = move-exception
            goto L2b
        L29:
            r6 = move-exception
            r3 = r2
        L2b:
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.b.lo.p.poi.con.plu.bu.poi183"
            java.lang.String r0 = "gegoodetp"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r2, r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r0)
        L3b:
            r0 = 13
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = r7.awemeid
            java.lang.String r0 = "group_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 0
            r2[r0] = r1
            java.lang.String r1 = "poi_enter_page"
            java.lang.String r0 = r7.from
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 1
            r2[r0] = r1
            r1 = 2
            kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r3)
            r2[r1] = r0
            java.lang.String r0 = "detail_enter_page"
            java.lang.String r3 = "poi_page"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "detail_enter_method"
            java.lang.String r0 = "auto_mv"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 4
            r2[r0] = r1
            java.lang.String r0 = "goods_detail_auto_mv"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
            r0 = 5
            r2[r0] = r1
            java.lang.String r1 = "page_poi_id"
            java.lang.String r0 = r7.poiId
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 6
            r2[r0] = r1
            java.lang.String r1 = "poi_enter_method"
            java.lang.String r0 = r7.enterMethod
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 7
            r2[r0] = r1
            java.lang.String r1 = "author_id"
            java.lang.String r0 = r7.authorId
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 8
            r2[r0] = r1
            X.167p r1 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIILL()
            java.lang.String r0 = r7.cityCode
            boolean r0 = r1.LIZ(r0)
            if (r0 != 0) goto Lab
            java.lang.String r4 = "0"
        Lab:
            java.lang.String r0 = "poi_device_samecity"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r4)
            r0 = 9
            r2[r0] = r1
            java.lang.String r0 = "client_enter_from"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
            r0 = 10
            r2[r0] = r1
            java.lang.String r1 = "enter_source"
            java.lang.String r0 = r7.enterSource
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 11
            r2[r0] = r1
            java.lang.String r1 = "trace_session_id"
            java.lang.String r0 = r7.sessionId
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 12
            r2[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1908220zeD.LIZ(com.ss.android.ugc.aweme.poi.model.PoiBundle):java.util.Map");
    }
}
