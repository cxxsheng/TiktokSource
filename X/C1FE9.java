package X;

/* renamed from: X.1FE9, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FE9 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r4, kotlin.jvm.functions.Function1 r5) {
        /*
            java.lang.String r0 = "resName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r3 = "ml_video_online_resource"
            java.lang.String r0 = "loader"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0pre r0 = X.C1532150pre.LJ
            java.lang.String r0 = r0.LIZ()
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GeckoUtils.getChannelPath(r0, r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            r1.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = com.ss.android.ugc.aweme.utils.GeckoUtils.checkIsExists(r3)
            if (r0 == 0) goto L5d
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            boolean r0 = r0.exists()
            if (r0 == 0) goto L5d
            if (r2 == 0) goto L5d
            java.io.File r1 = new java.io.File
            r1.<init>(r2)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L5d
            boolean r0 = r1.isFile()
            if (r0 == 0) goto L5d
            boolean r0 = r1.canRead()
            if (r0 == 0) goto L5d
            android.net.Uri r0 = android.net.Uri.fromFile(r1)
            if (r0 == 0) goto L5d
        L59:
            r5.invoke(r0)
            return
        L5d:
            X.1FRZ r0 = X.C1FRZ.LIZ
            r0.getClass()
            java.lang.String r0 = ""
            java.lang.String r0 = X.C1FRZ.LIZIZ(r3, r4, r0)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FE9.LIZ(java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
