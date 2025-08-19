package X;

import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0plw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528610plw {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        C1528620plx c1528620plx;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService == null || (c1528620plx = (C1528620plx) iBulletSettingsService.obtainSettings(C1528620plx.class)) == null || !c1528620plx.LIZ() || !Intrinsics.areEqual("BDUG_BID", str)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007e A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:4:0x000e, B:6:0x001a, B:8:0x0024, B:16:0x0097, B:9:0x0041, B:12:0x004d, B:13:0x0065, B:15:0x007e), top: B:24:0x000e }] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "srcUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            r5.element = r7
            if (r6 == 0) goto L7e
            com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r1 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE     // Catch: java.lang.Throwable -> L9a
            java.lang.String r0 = r6.getChannel()     // Catch: java.lang.Throwable -> L9a
            boolean r0 = r1.isNotNullOrEmpty(r0)     // Catch: java.lang.Throwable -> L9a
            if (r0 == 0) goto L41
            java.lang.String r0 = r6.getBundle()     // Catch: java.lang.Throwable -> L9a
            boolean r0 = r1.isNotNullOrEmpty(r0)     // Catch: java.lang.Throwable -> L9a
            if (r0 == 0) goto L41
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9a
            r1.<init>()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r0 = r6.getChannel()     // Catch: java.lang.Throwable -> L9a
            r1.append(r0)     // Catch: java.lang.Throwable -> L9a
            r0 = 95
            r1.append(r0)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r0 = r6.getBundle()     // Catch: java.lang.Throwable -> L9a
            r1.append(r0)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r2 = r1.toString()     // Catch: java.lang.Throwable -> L9a
            goto L7c
        L41:
            java.lang.String r0 = r6.getCdnUrl()     // Catch: java.lang.Throwable -> L9a
            boolean r0 = r1.isNotNullOrEmpty(r0)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = "{\n                    Ur…tring()\n                }"
            if (r0 == 0) goto L65
            java.lang.String r0 = r6.getCdnUrl()     // Catch: java.lang.Throwable -> L9a
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L9a
            android.net.Uri$Builder r0 = r0.buildUpon()     // Catch: java.lang.Throwable -> L9a
            android.net.Uri$Builder r0 = r0.clearQuery()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Throwable -> L9a
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)     // Catch: java.lang.Throwable -> L9a
            goto L7c
        L65:
            android.net.Uri r0 = android.net.Uri.parse(r7)     // Catch: java.lang.Throwable -> L9a
            android.net.Uri$Builder r0 = r0.buildUpon()     // Catch: java.lang.Throwable -> L9a
            android.net.Uri$Builder r0 = r0.clearQuery()     // Catch: java.lang.Throwable -> L9a
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Throwable -> L9a
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)     // Catch: java.lang.Throwable -> L9a
        L7c:
            if (r2 != 0) goto L97
        L7e:
            android.net.Uri r0 = android.net.Uri.parse(r7)     // Catch: java.lang.Throwable -> L9a
            android.net.Uri$Builder r0 = r0.buildUpon()     // Catch: java.lang.Throwable -> L9a
            android.net.Uri$Builder r0 = r0.clearQuery()     // Catch: java.lang.Throwable -> L9a
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r0 = "parse(srcUrl).buildUpon(…uery().build().toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> L9a
        L97:
            r5.element = r2     // Catch: java.lang.Throwable -> L9a
            return r2
        L9a:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.bul.pre12.ut.PreloadHelper"
            java.lang.String r2 = "generateKey"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r3 == 0) goto Lcd
            com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger r2 = com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger.INSTANCE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "generateKey error "
            r1.<init>(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r2.getClass()
            com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger.LIZIZ(r0)
        Lcd:
            T r0 = r5.element
            java.lang.String r0 = (java.lang.String) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1528610plw.LIZIZ(com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9 A[Catch: all -> 0x0112, PHI: r1
      0x00a9: PHI (r1v7 java.lang.String) = (r1v4 java.lang.String), (r1v8 java.lang.String) binds: [B:32:0x00a7, B:30:0x009f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0112, blocks: (B:25:0x007f, B:27:0x008a, B:29:0x009b, B:33:0x00a9, B:35:0x00af, B:37:0x00b7, B:39:0x00bc, B:31:0x00a1, B:40:0x00bf, B:42:0x00c7, B:43:0x00d2, B:45:0x00d8, B:47:0x00e0, B:51:0x00e9, B:52:0x00ec, B:54:0x00f4, B:57:0x00fb, B:59:0x00ff, B:61:0x0107, B:64:0x010e), top: B:69:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af A[Catch: all -> 0x0112, PHI: r1
      0x00af: PHI (r1v6 java.lang.String) = (r1v4 java.lang.String), (r1v7 java.lang.String) binds: [B:32:0x00a7, B:34:0x00ad] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0112, blocks: (B:25:0x007f, B:27:0x008a, B:29:0x009b, B:33:0x00a9, B:35:0x00af, B:37:0x00b7, B:39:0x00bc, B:31:0x00a1, B:40:0x00bf, B:42:0x00c7, B:43:0x00d2, B:45:0x00d8, B:47:0x00e0, B:51:0x00e9, B:52:0x00ec, B:54:0x00f4, B:57:0x00fb, B:59:0x00ff, B:61:0x0107, B:64:0x010e), top: B:69:0x007f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig LIZJ(com.bytedance.ies.bullet.preloadv2.cache.PreloadItem r8, android.net.Uri r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1528610plw.LIZJ(com.bytedance.ies.bullet.preloadv2.cache.PreloadItem, android.net.Uri, java.lang.String):com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig");
    }
}
