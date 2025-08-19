package com.bytedance.android.live.core.utils.screen;

import X.C12EH;
import X.C690402fz;
import X.InterfaceC690502g0;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.utility.reflect.ReflectException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class DigHoleScreenCheckerManager {
    public static final Map<String, InterfaceC690502g0> LIZIZ = new HashMap<String, InterfaceC690502g0>() { // from class: com.bytedance.android.live.core.utils.screen.DigHoleScreenCheckerManager.1
        {
            put("OPPO", new InterfaceC690502g0() { // from class: X.02UP
                @Override // X.InterfaceC690502g0
                public final boolean LIZIZ(Context context) {
                    try {
                        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.scr1.man2.opp3", "isdig1hol1scr", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return false;
                    }
                }
            });
            put("VIVO", new InterfaceC690502g0() { // from class: X.02UO
                @Override // X.InterfaceC690502g0
                public final boolean LIZIZ(Context context) {
                    boolean zBooleanValue = false;
                    try {
                        zBooleanValue = ((Boolean) Reflect.on("android.util.FtFeature").call("isFeatureSupport", new Class[]{Integer.class}, 32).get()).booleanValue();
                        return zBooleanValue;
                    } catch (ReflectException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.scr1.man2.viv6", "isdig1hol1scr", "com/bytedance/common/utility/reflect/ReflectException", ProfileManager.VERSION);
                        return zBooleanValue;
                    }
                }
            });
            put("HISENSE", new InterfaceC690502g0() { // from class: X.02UM
                @Override // X.InterfaceC690502g0
                public final boolean LIZIZ(Context context) {
                    try {
                        String strLIZ = C02UJ.LIZ("ro.hmct.notch_height");
                        String strLIZ2 = C02UJ.LIZ("ro.hmct.notch_width");
                        if (!TextUtils.equals(strLIZ.trim(), "0") && !TextUtils.isEmpty(strLIZ.trim()) && !TextUtils.equals(strLIZ2.trim(), "0")) {
                            if (!TextUtils.isEmpty(strLIZ2.trim())) {
                                return true;
                            }
                        }
                        return false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.scr1.man2.his2", "isdig1hol1scr", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
            });
            put("HUAWEI", new C12EH());
            put("XIAOMI", new InterfaceC690502g0() { // from class: X.02UL
                @Override // X.InterfaceC690502g0
                public final boolean LIZIZ(Context context) {
                    try {
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.sys21", "gint3", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    }
                    if (Integer.parseInt(C02UJ.LIZ("ro.miui.notch").trim()) != 1) {
                        return false;
                    }
                    return true;
                }
            });
            put("ASUS", new InterfaceC690502g0() { // from class: X.02UK
                @Override // X.InterfaceC690502g0
                public final boolean LIZIZ(Context context) {
                    try {
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.sys21", "gint3", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    }
                    if (Integer.parseInt(C02UJ.LIZ("persist.sys.notchui.enable").trim()) != 1) {
                        return false;
                    }
                    return true;
                }
            });
            put("ONEPLUS", new InterfaceC690502g0() { // from class: X.02UN
                public static final List<String> LIZ = Arrays.asList("ONEPLUS A6000");

                @Override // X.InterfaceC690502g0
                public final boolean LIZIZ(Context context) {
                    return LIZ.contains(Build.MODEL);
                }
            });
        }
    };
    public static final Map<String, InterfaceC690502g0> LIZJ = new HashMap<String, InterfaceC690502g0>() { // from class: com.bytedance.android.live.core.utils.screen.DigHoleScreenCheckerManager.2
        {
            put("HONOR", new C690402fz());
        }
    };
    public final boolean LIZ;

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DigHoleScreenCheckerManager(android.content.Context r10) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r9 = this;
            r9.<init>()
            boolean r0 = r10 instanceof android.app.Activity
            java.lang.String r7 = "c.b.a.l.co.ut.scr1.dig7"
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            r4 = 1
            r8 = 0
            if (r0 == 0) goto L70
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L70
            r0 = r10
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r0 = r0.getWindow()
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            java.lang.Class r2 = r3.getClass()     // Catch: java.lang.Exception -> L61
            java.lang.String r1 = "getRootWindowInsets"
            java.lang.Class[] r0 = new java.lang.Class[r8]     // Catch: java.lang.Exception -> L61
            java.lang.reflect.Method r1 = r2.getMethod(r1, r0)     // Catch: java.lang.Exception -> L61
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L61
            java.lang.Object r3 = r1.invoke(r3, r0)     // Catch: java.lang.Exception -> L61
            java.lang.Class r2 = r3.getClass()     // Catch: java.lang.Exception -> L61
            java.lang.String r1 = "getDisplayCutout"
            java.lang.Class[] r0 = new java.lang.Class[r8]     // Catch: java.lang.Exception -> L61
            java.lang.reflect.Method r1 = r2.getDeclaredMethod(r1, r0)     // Catch: java.lang.Exception -> L61
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L61
            java.lang.Object r3 = r1.invoke(r3, r0)     // Catch: java.lang.Exception -> L61
            java.lang.Class r2 = r3.getClass()     // Catch: java.lang.Exception -> L61
            java.lang.String r1 = "getBoundingRects"
            java.lang.Class[] r0 = new java.lang.Class[r8]     // Catch: java.lang.Exception -> L61
            java.lang.reflect.Method r1 = r2.getMethod(r1, r0)     // Catch: java.lang.Exception -> L61
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L61
            java.lang.Object r0 = r1.invoke(r3, r0)     // Catch: java.lang.Exception -> L61
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L70
            int r0 = r0.size()     // Catch: java.lang.Exception -> L61
            if (r0 <= 0) goto L70
            goto Lc0
        L61:
            r2 = move-exception
            java.lang.String r0 = "isdig1hol1foanp"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r7, r0, r5, r6)
            java.lang.String r1 = "DigHoleCheck"
            java.lang.String r0 = android.util.Log.getStackTraceString(r2)
            com.ss.alog.middleware.ALogService.dSafely(r1, r0)
        L70:
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = r0.toUpperCase()     // Catch: java.lang.Exception -> Lb0
            java.lang.String r2 = r0.trim()     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = android.os.Build.BRAND     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = r0.toUpperCase()     // Catch: java.lang.Exception -> Lb0
            java.lang.String r1 = r0.trim()     // Catch: java.lang.Exception -> Lb0
            java.util.Map<java.lang.String, X.02g0> r0 = com.bytedance.android.live.core.utils.screen.DigHoleScreenCheckerManager.LIZIZ     // Catch: java.lang.Exception -> Lb0
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Exception -> Lb0
            java.lang.Object r3 = r0.get(r2)     // Catch: java.lang.Exception -> Lb0
            X.02g0 r3 = (X.InterfaceC690502g0) r3     // Catch: java.lang.Exception -> Lb0
            java.util.Map<java.lang.String, X.02g0> r0 = com.bytedance.android.live.core.utils.screen.DigHoleScreenCheckerManager.LIZJ     // Catch: java.lang.Exception -> Lb0
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Exception -> Lb0
            java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Exception -> Lb0
            X.02g0 r2 = (X.InterfaceC690502g0) r2     // Catch: java.lang.Exception -> Lb0
            if (r3 == 0) goto La1
            boolean r0 = r3.LIZIZ(r10)     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto La1
            goto La3
        La1:
            r1 = 0
            goto La4
        La3:
            r1 = 1
        La4:
            if (r2 == 0) goto Lbb
            if (r3 == r2) goto Lbb
            boolean r0 = r2.LIZIZ(r10)     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lbb
            r0 = 1
            goto Lbc
        Lb0:
            r1 = move-exception
            java.lang.String r0 = "isdig1hol1fobra"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r0, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        Lb9:
            r4 = 0
            goto Lc0
        Lbb:
            r0 = 0
        Lbc:
            if (r1 != 0) goto Lc0
            if (r0 == 0) goto Lb9
        Lc0:
            r9.LIZ = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.screen.DigHoleScreenCheckerManager.<init>(android.content.Context):void");
    }
}
