package X;

/* renamed from: X.0je4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293090je4 {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r6, android.content.Intent r7) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5 = 0
            if (r7 == 0) goto Lc9
            android.os.Bundle r1 = r7.getExtras()
            if (r1 == 0) goto Lc9
            java.lang.String r0 = "type"
            java.lang.Object r0 = r1.get(r0)
        L14:
            if (r0 == 0) goto Lc6
            java.lang.String r1 = r0.toString()
        L1a:
            java.lang.String r0 = "4"
            boolean r0 = X.C1020003s3.LIZ(r1, r0)
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.app.SharePrefCache r0 = com.ss.android.ugc.aweme.app.SharePrefCache.inst()
            com.ss.android.ugc.aweme.app.SharePrefCacheItem r0 = r0.getBillboardStarScheme()
            java.lang.Object r1 = r0.getCache()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = X.C1020003s3.LIZIZ(r1)
            if (r0 != 0) goto L7d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            X.029F r4 = X.C029G.LIZ(r1)
            java.lang.String r3 = "target"
            if (r7 == 0) goto Lc4
            android.net.Uri r0 = r7.getData()
            if (r0 == 0) goto Lc4
            java.lang.String r2 = r0.getQueryParameter(r3)
        L4b:
            java.lang.String r1 = "sub_type"
            if (r7 == 0) goto L59
            android.net.Uri r0 = r7.getData()
            if (r0 == 0) goto L59
            java.lang.String r5 = r0.getQueryParameter(r1)
        L59:
            boolean r0 = X.C1020003s3.LIZIZ(r2)
            if (r0 != 0) goto L73
            boolean r0 = X.C1020003s3.LIZIZ(r5)
            if (r0 != 0) goto L73
            java.lang.String r0 = java.lang.String.valueOf(r2)
            r4.LIZ(r3, r0)
            java.lang.String r0 = java.lang.String.valueOf(r5)
            r4.LIZ(r1, r0)
        L73:
            android.net.Uri r0 = r4.LIZIZ()
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L8e
        L7d:
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r1 = "hot_spot_lynx_ranking_list_url"
            java.lang.String r0 = "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fhot_spot%2Ffe_lynx_hot_list%2Ftemplate.js&channel=fe_lynx_hot_list&bundle=template.js&use_bdx=1&dynamic=3&enable_font_scale=1&trans_status_bar=1"
            java.lang.String r1 = r2.getStringValue(r1, r0)
            java.lang.String r0 = "getStringValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L8e:
            android.net.Uri r0 = android.net.Uri.parse(r1)
            android.net.Uri$Builder r4 = r0.buildUpon()
            java.lang.String r0 = "buildUpon(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            if (r7 == 0) goto L102
            android.net.Uri r3 = r7.getData()
            if (r3 == 0) goto Ld5
            java.util.Set r1 = r3.getQueryParameterNames()
            java.lang.String r0 = "getQueryParameterNames(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r2 = r1.iterator()
        Lb0:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lcc
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = r3.getQueryParameter(r1)
            r4.appendQueryParameter(r1, r0)
            goto Lb0
        Lc4:
            r2 = r5
            goto L4b
        Lc6:
            r1 = r5
            goto L1a
        Lc9:
            r0 = r5
            goto L14
        Lcc:
            java.lang.String r0 = r3.getFragment()
            if (r0 == 0) goto Ld5
            r4.fragment(r0)
        Ld5:
            android.os.Bundle r3 = r7.getExtras()
            if (r3 == 0) goto L102
            java.util.Set r1 = r3.keySet()
            java.lang.String r0 = "keySet(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r2 = r1.iterator()
        Le8:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L102
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r3.get(r1)
            if (r0 == 0) goto Le8
            java.lang.String r0 = r0.toString()
            r4.appendQueryParameter(r1, r0)
            goto Le8
        L102:
            android.net.Uri r0 = r4.build()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r6, r1)
            if (r7 == 0) goto L118
            r0.withParam(r7)
        L118:
            r0.open()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1293090je4.LIZ(android.content.Context, android.content.Intent):void");
    }
}
