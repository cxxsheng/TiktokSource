package X;

/* renamed from: X.09J7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09J7 {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r6, com.ss.android.ugc.aweme.lvideo.EntItemStruct r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r5 = "aweme"
            java.lang.String r4 = "theater"
            java.lang.String r3 = ""
            boolean r0 = X.C019E.LIZ()
            if (r0 == 0) goto L4a
            if (r7 == 0) goto L56
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            if (r0 == 0) goto L4b
            boolean r1 = r0.isCopyRightLongVideo()
            r0 = 1
            if (r1 != r0) goto L4b
        L20:
            android.net.Uri r2 = android.net.Uri.parse(r6)
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            android.net.Uri$Builder r0 = r0.scheme(r5)
            android.net.Uri$Builder r0 = r0.authority(r4)
            android.net.Uri$Builder r1 = r0.appendPath(r3)
            java.lang.String r0 = r2.getEncodedQuery()
            android.net.Uri$Builder r0 = r1.encodedQuery(r0)
            android.net.Uri r0 = r0.build()
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
        L4a:
            return r6
        L4b:
            com.ss.android.ugc.aweme.lvideo.EntHistoryInfo r0 = r7.getHistoryInfo()
            if (r0 == 0) goto L56
            java.lang.String r0 = r0.getAlbumId()
            goto L57
        L56:
            r0 = 0
        L57:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4a
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09J7.LIZ(java.lang.String, com.ss.android.ugc.aweme.lvideo.EntItemStruct):java.lang.String");
    }
}
