package X;

import com.bytedance.news.common.service.manager.IService;
import java.util.HashMap;

/* renamed from: X.0l10, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345750l10 {
    public static final C1345750l10 LIZLLL = new C1345750l10();
    public static final HashMap<Class<?>, Object> LIZ = new HashMap<>();
    public static final HashMap<Class<?>, Class<InterfaceC1345730l0y<?>>> LIZIZ = new HashMap<>();
    public static final HashMap<Class<?>, Class<IService>> LIZJ = new HashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045 A[Catch: all -> 0x006d, TryCatch #0 {, blocks: (B:7:0x000b, B:9:0x0016, B:11:0x001e, B:13:0x0028, B:15:0x002e, B:18:0x0045, B:20:0x004f, B:22:0x0057, B:24:0x005d, B:26:0x0063, B:17:0x0042), top: B:33:0x000b }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends com.bytedance.news.common.service.manager.IService> T LIZ(java.lang.Class<T> r5) {
        /*
            boolean r0 = r5.isInterface()
            r4 = 0
            if (r0 != 0) goto L8
            return r4
        L8:
            X.0l10 r3 = X.C1345750l10.LIZLLL
            monitor-enter(r3)
            java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = com.bytedance.news.common.service.manager.ServiceManager.getService(r5)     // Catch: java.lang.Throwable -> L6d
            com.bytedance.news.common.service.manager.IService r0 = (com.bytedance.news.common.service.manager.IService) r0     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L42
            java.util.HashMap<java.lang.Class<?>, java.lang.Object> r0 = X.C1345750l10.LIZ     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L42
            java.util.HashMap<java.lang.Class<?>, java.lang.Class<com.bytedance.news.common.service.manager.IService>> r0 = X.C1345750l10.LIZJ     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r1 = r0.get(r5)     // Catch: java.lang.Throwable -> L6d
            java.lang.Class r1 = (java.lang.Class) r1     // Catch: java.lang.Throwable -> L6d
            if (r1 == 0) goto L45
            boolean r0 = r5.isAssignableFrom(r1)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L45
            java.util.HashMap<java.lang.Class<?>, java.lang.Object> r2 = X.C1345750l10.LIZ     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r1 = r1.newInstance()     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = "implClazz.newInstance()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L6d
            r2.put(r5, r1)     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r2.get(r5)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L45
        L42:
            com.bytedance.news.common.service.manager.IService r0 = (com.bytedance.news.common.service.manager.IService) r0     // Catch: java.lang.Throwable -> L6d
            goto L6b
        L45:
            java.util.HashMap<java.lang.Class<?>, java.lang.Class<X.0l0y<?>>> r0 = X.C1345750l10.LIZIZ     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> L6d
            java.lang.Class r0 = (java.lang.Class) r0     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L69
            java.lang.Object r0 = r0.newInstance()     // Catch: java.lang.Throwable -> L6d
            X.0l0y r0 = (X.InterfaceC1345730l0y) r0     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L69
            java.lang.Object r1 = r0.LIZ()     // Catch: java.lang.Throwable -> L6d
            if (r1 == 0) goto L69
            boolean r0 = r5.isInstance(r1)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L69
            java.util.HashMap<java.lang.Class<?>, java.lang.Object> r0 = X.C1345750l10.LIZ     // Catch: java.lang.Throwable -> L6d
            r0.put(r5, r1)     // Catch: java.lang.Throwable -> L6d
            r4 = r1
        L69:
            r0 = r4
            goto L42
        L6b:
            monitor-exit(r3)
            return r0
        L6d:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1345750l10.LIZ(java.lang.Class):com.bytedance.news.common.service.manager.IService");
    }
}
