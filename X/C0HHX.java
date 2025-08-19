package X;

/* renamed from: X.0HHX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHX {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r7, android.net.Uri r8) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "uri"
            r4 = r8
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r6 = 0
            if (r7 != 0) goto Lb
            return r6
        Lb:
            java.lang.String r1 = r4.getScheme()
            java.lang.String r0 = "content"
            r2 = 1
            boolean r0 = kotlin.text.StringsKt.equals(r0, r1, r2)
            if (r0 == 0) goto L5d
            java.lang.String r1 = "com.google.android.apps.photos.content"
            java.lang.String r0 = r4.getAuthority()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L29
            java.lang.String r6 = r4.getLastPathSegment()
        L28:
            return r6
        L29:
            java.lang.String r2 = "_data"
            java.lang.String[] r5 = new java.lang.String[]{r2}
            android.content.ContentResolver r3 = r7.getContentResolver()     // Catch: java.lang.Throwable -> L56
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: java.lang.Throwable -> L56
            r7 = r6
            r8 = r6
            android.database.Cursor r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L56
            if (r1 == 0) goto L4d
            boolean r0 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L53
            if (r0 == 0) goto L4d
            int r0 = r1.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L53
            java.lang.String r6 = r1.getString(r0)     // Catch: java.lang.Throwable -> L53
            goto L4f
        L4d:
            if (r1 == 0) goto L28
        L4f:
            r1.close()
            return r6
        L53:
            r0 = move-exception
            r6 = r1
            goto L57
        L56:
            r0 = move-exception
        L57:
            if (r6 == 0) goto L5c
            r6.close()
        L5c:
            throw r0
        L5d:
            java.lang.String r1 = "file"
            java.lang.String r0 = r4.getScheme()
            boolean r0 = kotlin.text.StringsKt.equals(r1, r0, r2)
            if (r0 == 0) goto L6e
            java.lang.String r0 = r4.getPath()
            return r0
        L6e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HHX.LIZ(android.content.Context, android.net.Uri):java.lang.String");
    }
}
