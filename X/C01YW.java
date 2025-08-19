package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("network_monitor_manager_config")
/* renamed from: X.01YW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YW {

    @Group
    public static final C394001Yh LIZ = new C394001Yh(true, true, true, true, true, true);
    public static Long LIZIZ;
    public static C394001Yh LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000c, B:8:0x0013, B:11:0x0036, B:13:0x003a, B:10:0x001b), top: B:20:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C394001Yh LIZ() {
        /*
            X.01Yh r0 = X.C01YW.LIZJ     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L1b
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L3d
            java.lang.Long r0 = X.C01YW.LIZIZ     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L11
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L3d
            goto L13
        L11:
            r0 = 0
        L13:
            long r3 = r3 - r0
            r1 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L36
        L1b:
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L3d
            java.lang.String r1 = "network_monitor_manager_config"
            java.lang.Class<X.01Yh> r0 = X.C394001Yh.class
            java.lang.Object r0 = r2.getValue(r1, r0)     // Catch: java.lang.Throwable -> L3d
            X.01Yh r0 = (X.C394001Yh) r0     // Catch: java.lang.Throwable -> L3d
            X.C01YW.LIZJ = r0     // Catch: java.lang.Throwable -> L3d
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L3d
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L3d
            X.C01YW.LIZIZ = r0     // Catch: java.lang.Throwable -> L3d
        L36:
            X.01Yh r0 = X.C01YW.LIZJ     // Catch: java.lang.Throwable -> L3d
            if (r0 != 0) goto L4f
            X.01Yh r0 = X.C01YW.LIZ     // Catch: java.lang.Throwable -> L3d
            return r0
        L3d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ne.set1.net68"
            java.lang.String r2 = "g"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.01Yh r0 = X.C01YW.LIZJ
            if (r0 != 0) goto L4f
            X.01Yh r0 = X.C01YW.LIZ
        L4f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C01YW.LIZ():X.01Yh");
    }
}
