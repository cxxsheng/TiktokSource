package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0I2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464250I2i {
    public static Boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static Boolean LIZLLL;
    public static Application LJ;
    public static C0HU8 LJFF;
    public static final TransmitHandler LJI;
    public static Keva LJII;
    public static int LJIIIIZZ;
    public static boolean LJIIIZ;
    public static boolean LJIIJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FastBootLauncher_<clinit>_mUIHandler");
        LJI = transmitHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ() {
        /*
            boolean r0 = X.C464250I2i.LIZIZ
            r3 = 0
            if (r0 == 0) goto L6a
            java.lang.Boolean r0 = X.C464250I2i.LIZ
            r2 = 1
            if (r0 != 0) goto L52
            com.bytedance.keva.Keva r1 = X.C464250I2i.LJII
            if (r1 == 0) goto L6b
            java.lang.String r0 = "enable_fast_boot_key_name"
            boolean r0 = r1.getBoolean(r0, r3)
            if (r0 == 0) goto L6b
            java.lang.Boolean r0 = X.C464310I2o.LIZ
            if (r0 != 0) goto L2a
            com.bytedance.keva.Keva r1 = X.C464310I2o.LIZIZ()
            java.lang.String r0 = "fastboot_setting_enabled"
            boolean r0 = r1.getBoolean(r0, r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            X.C464310I2o.LIZ = r0
        L2a:
            java.lang.Boolean r0 = X.C464310I2o.LIZ
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6b
            r0 = 1
        L33:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            X.C464250I2i.LIZ = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enable is "
            r1.append(r0)
            java.lang.Boolean r0 = X.C464250I2i.LIZ
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "FastBootLauncher"
            com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog.LIZ(r0, r2, r1)
        L52:
            java.lang.Boolean r0 = X.C464250I2i.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.local_test.LocalTestApi r1 = com.ss.android.ugc.aweme.local_test.LocalTest.get()
            android.app.Application r0 = X.C464250I2i.LJ
            boolean r0 = r1.isFastbotRun(r0)
            if (r0 != 0) goto L6a
            r3 = 1
        L6a:
            return r3
        L6b:
            r0 = 0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C464250I2i.LIZ():boolean");
    }
}
