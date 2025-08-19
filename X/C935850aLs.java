package X;

import android.content.Context;
import android.os.BatteryManager;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935850aLs {
    public static BatteryManager LIZ;

    public static boolean LIZ(Context context) {
        if (context != null && LIZJ(context) != null) {
            return true;
        }
        return false;
    }

    public static BatteryManager LIZJ(Context context) {
        if (LIZ == null) {
            synchronized (C935850aLs.class) {
                if (LIZ == null) {
                    LIZ = (BatteryManager) context.getSystemService("batterymanager");
                }
            }
        }
        return LIZ;
    }

    public static long LIZIZ(Context context) {
        BatteryManager batteryManagerLIZJ;
        try {
            if (!LIZ(context) || (batteryManagerLIZJ = LIZJ(context)) == null) {
                return -1L;
            }
            return batteryManagerLIZJ.getLongProperty(1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.bat", "getBatteryChargeCounter", "java/lang/Exception", ProfileManager.VERSION);
            return -1L;
        }
    }

    public static int LIZLLL(Context context) {
        BatteryManager batteryManagerLIZJ;
        try {
            if (Build.VERSION.SDK_INT < 26 || !LIZ(context) || (batteryManagerLIZJ = LIZJ(context)) == null) {
                return -1;
            }
            return batteryManagerLIZJ.getIntProperty(6);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.bat", "getBatteryStatus", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public static double LJFF(Context context) {
        if (!LIZ(context)) {
            return -1.0d;
        }
        try {
            return (LIZJ(context).getLongProperty(5) / 1.0E9d) / 1000.0d;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.bat", "gene", "java/lang/Exception", ProfileManager.VERSION);
            return -1.0d;
        }
    }

    public static float LJI(Context context) {
        if (!LIZ(context)) {
            return -1.0f;
        }
        try {
            return LIZJ(context).getLongProperty(3) / 1000.0f;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.bat", "ggal2avg", "java/lang/Exception", ProfileManager.VERSION);
            return -1.0f;
        }
    }

    public static long LJ(Context context) {
        BatteryManager batteryManagerLIZJ;
        try {
            if (!LIZ(context) || (batteryManagerLIZJ = LIZJ(context)) == null) {
                return -1L;
            }
            int intProperty = batteryManagerLIZJ.getIntProperty(4);
            long longProperty = batteryManagerLIZJ.getLongProperty(1);
            if (intProperty <= 0 || longProperty == Long.MIN_VALUE) {
                return -1L;
            }
            if (Math.abs((longProperty / intProperty) * 100) < 50000) {
                longProperty *= 1000;
            }
            if (longProperty < 0) {
                return -longProperty;
            }
            return longProperty;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.bat", "getCalibrateBatteryChargeCounter", "java/lang/Exception", ProfileManager.VERSION);
            return -1L;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
    
        if (r0 == 1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float LJII(android.content.Context r9) {
        /*
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            boolean r0 = LIZ(r9)     // Catch: java.lang.Exception -> Lb7
            if (r0 != 0) goto L9
            return r8
        L9:
            if (r9 != 0) goto Lc
            return r8
        Lc:
            android.os.BatteryManager r1 = LIZJ(r9)     // Catch: java.lang.Exception -> Lb7
            if (r1 != 0) goto L13
            return r8
        L13:
            r0 = 2
            long r0 = r1.getLongProperty(r0)     // Catch: java.lang.Exception -> Lb7
            float r2 = (float) r0     // Catch: java.lang.Exception -> Lb7
            r0 = -887581056(0xffffffffcb189680, float:-1.0E7)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto Lb6
            r0 = 1259902592(0x4b189680, float:1.0E7)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 > 0) goto Lb6
            java.lang.String r7 = android.os.Build.MANUFACTURER     // Catch: java.lang.Exception -> Lb7
            r4 = 1
            if (r7 == 0) goto L39
            java.lang.String r1 = r7.toLowerCase()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = "huawei"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto L39
            goto L40
        L39:
            java.lang.String r0 = "EMUI"
            boolean r0 = X.C455130HmG.LIZ(r0)     // Catch: java.lang.Exception -> Lb7
            goto L41
        L40:
            r0 = 1
        L41:
            r6 = -971227136(0xffffffffc61c4000, float:-10000.0)
            r5 = 1148846080(0x447a0000, float:1000.0)
            if (r0 != 0) goto Laf
            if (r7 == 0) goto L57
            java.lang.String r1 = r7.toLowerCase()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = "honor"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto L57
            goto Laf
        L57:
            int r1 = X.C455130HmG.LIZIZ     // Catch: java.lang.Exception -> Lb7
            r0 = -1
            if (r1 == r0) goto L5f
            if (r1 != r4) goto L8d
            goto L86
        L5f:
            java.lang.String r3 = android.os.Build.HARDWARE     // Catch: java.lang.Exception -> Lb7
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto L81
            java.lang.String r1 = r3.toLowerCase()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = "hi"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Exception -> Lb7
            if (r0 != 0) goto L7f
            java.lang.String r1 = r3.toLowerCase()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = "kirin"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto L81
        L7f:
            r0 = 1
            goto L82
        L81:
            r0 = 0
        L82:
            X.C455130HmG.LIZIZ = r0     // Catch: java.lang.Exception -> Lb7
            if (r0 != r4) goto L8d
        L86:
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto L8b
            float r2 = r2 / r5
        L8b:
            float r0 = -r2
            return r0
        L8d:
            if (r7 == 0) goto L9c
            java.lang.String r1 = r7.toLowerCase()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = "oppo"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto L9c
            goto La6
        L9c:
            java.lang.String r0 = "OPPO"
            boolean r0 = X.C455130HmG.LIZ(r0)     // Catch: java.lang.Exception -> Lb7
            if (r0 != 0) goto La6
            float r2 = r2 / r5
            return r2
        La6:
            r0 = 1176256512(0x461c4000, float:10000.0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lae
            float r2 = r2 / r5
        Lae:
            return r2
        Laf:
            int r1 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            float r0 = -r2
            if (r1 >= 0) goto Lb5
            float r0 = r0 / r5
        Lb5:
            return r0
        Lb6:
            return r8
        Lb7:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.pe.bat"
            java.lang.String r2 = "ggal2now"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C935850aLs.LJII(android.content.Context):float");
    }
}
