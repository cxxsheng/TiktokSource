package X;

/* renamed from: X.0ia2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252150ia2 {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static final Object LIZJ = new Object();

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r5) {
        /*
            boolean r0 = X.C1252150ia2.LIZIZ
            if (r0 != 0) goto L4b
            if (r5 == 0) goto L4b
            java.lang.Object r4 = X.C1252150ia2.LIZJ
            monitor-enter(r4)
            boolean r0 = X.C1252150ia2.LIZIZ     // Catch: java.lang.Throwable -> L48
            if (r0 != 0) goto L46
            java.lang.String r2 = com.ss.android.ugc.aweme.lego.utils.ProcessUtils.getCurProcessName(r5)     // Catch: java.lang.Throwable -> L48
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = "keva_new_user_repo_"
            r1.append(r0)     // Catch: java.lang.Throwable -> L48
            r1.append(r2)     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L48
            com.bytedance.keva.Keva r3 = com.bytedance.keva.Keva.getRepo(r0)     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = "is_new_user"
            r2 = 1
            boolean r0 = r3.getBoolean(r0, r2)     // Catch: java.lang.Throwable -> L48
            r1 = 0
            if (r0 == 0) goto L3c
            X.0imc r0 = X.C997103oM.LIZ     // Catch: java.lang.Throwable -> L48
            r0.getClass()     // Catch: java.lang.Throwable -> L48
            boolean r0 = X.C1259950imc.LJIIJJI()     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L3c
            r0 = 1
            goto L3d
        L3c:
            r0 = 0
        L3d:
            X.C1252150ia2.LIZ = r0     // Catch: java.lang.Throwable -> L48
            X.C1252150ia2.LIZIZ = r2     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = "is_new_user"
            r3.storeBoolean(r0, r1)     // Catch: java.lang.Throwable -> L48
        L46:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L48
            return
        L48:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L48
            throw r0
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252150ia2.LIZ(android.content.Context):void");
    }
}
