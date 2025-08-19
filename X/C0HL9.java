package X;

/* renamed from: X.0HL9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HL9 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.File LIZ(android.content.Context r7) throws java.io.IOException {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r5 = "miniapp_cover"
            java.lang.String r6 = "1"
            java.lang.String r4 = "c.b.a.l.o.im.ba.ut.FileUtils"
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()     // Catch: java.lang.NullPointerException -> L13
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.NullPointerException -> L13
            goto L1d
        L13:
            r2 = move-exception
            java.lang.String r1 = "getCacheDirectory"
            java.lang.String r0 = "java/lang/NullPointerException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r6)
            java.lang.String r1 = ""
        L1d:
            java.lang.String r0 = "mounted"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L43
            java.io.File r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            boolean r0 = r3.exists()
            if (r0 != 0) goto L4d
            boolean r0 = r3.mkdirs()
            if (r0 == 0) goto L43
            java.io.File r1 = new java.io.File     // Catch: java.io.IOException -> L45
            java.lang.String r0 = ".nomedia"
            r1.<init>(r3, r0)     // Catch: java.io.IOException -> L45
            r1.createNewFile()     // Catch: java.io.IOException -> L45
            goto L4d
        L43:
            r3 = 0
            goto L4d
        L45:
            r2 = move-exception
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "gext2cadir"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r6)
        L4d:
            if (r3 != 0) goto L53
            java.io.File r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r7)
        L53:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.io.File r1 = new java.io.File
            r1.<init>(r3, r5)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L68
            boolean r0 = r1.mkdir()
            if (r0 != 0) goto L68
            return r3
        L68:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HL9.LIZ(android.content.Context):java.io.File");
    }
}
