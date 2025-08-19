package X;

/* renamed from: X.0HLB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HLB {
    public static volatile String LIZ;
    public static volatile long LIZIZ;
    public static final String LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    static {
        /*
            java.lang.String r0 = X.C0HLB.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r3 = ""
            if (r0 != 0) goto L23
            long r4 = java.lang.System.currentTimeMillis()
            long r0 = X.C0HLB.LIZIZ
            long r4 = r4 - r0
            r1 = 5000(0x1388, double:2.4703E-320)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L23
            java.lang.String r1 = X.C0HLB.LIZ
        L19:
            java.lang.String r0 = "mounted"
            boolean r0 = r0.equals(r1)
            r1 = 0
            if (r0 == 0) goto L40
            goto L34
        L23:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L32
            X.C0HLB.LIZIZ = r0     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()     // Catch: java.lang.Throwable -> L32
            X.C0HLB.LIZ = r0     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = X.C0HLB.LIZ     // Catch: java.lang.Throwable -> L32
            goto L19
        L32:
            r1 = r3
            goto L19
        L34:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Throwable -> L40
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L40
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r0)     // Catch: java.lang.Throwable -> L40
            if (r0 != 0) goto L45
        L40:
            java.io.File r0 = new java.io.File
            r0.<init>(r3)
        L45:
            java.lang.String r2 = r0.getAbsolutePath()
            X.C0HLB.LIZ = r1
            r0 = -1
            X.C0HLB.LIZIZ = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = "/ssvideo"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0HLB.LIZJ = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = "/tt_video"
            r1.append(r0)
            java.lang.String r0 = "/vesdk/xg/workspace/"
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HLB.<clinit>():void");
    }
}
