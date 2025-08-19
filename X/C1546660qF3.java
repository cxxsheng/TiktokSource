package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* renamed from: X.0qF3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546660qF3 {
    public static int LIZ(Context context) {
        int iIntValue = 0;
        if ("Xiaomi".equals(Build.MANUFACTURER)) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(context.getClassLoader(), "android.os.SystemProperties");
                iIntValue = ((Integer) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, new String("ro.miui.notch"), new Integer(0))).intValue();
                return iIntValue;
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.con1.all2", "gint3", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iIntValue;
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.con1.all2", "gint3", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return iIntValue;
            } catch (IllegalArgumentException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ap.con1.all2", "gint3", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return iIntValue;
            } catch (NoSuchMethodException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ap.con1.all2", "gint3", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                return iIntValue;
            } catch (InvocationTargetException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ap.con1.all2", "gint3", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
        }
        return iIntValue;
    }

    public static boolean LIZIZ(Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if ((context instanceof Activity) && Build.VERSION.SDK_INT >= 28) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
            try {
                Object objInvoke = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getClass().getMethod("getRootWindowInsets", new Class[0]).invoke(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Object[0]);
                Object objInvoke2 = objInvoke.getClass().getDeclaredMethod("getDisplayCutout", new Class[0]).invoke(objInvoke, new Object[0]);
                List list = (List) objInvoke2.getClass().getMethod("getBoundingRects", new Class[0]).invoke(objInvoke2, new Object[0]);
                if (list == null) {
                    return false;
                }
                if (list.size() <= 0) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.con1.all2", "isalscrfoanp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(android.content.Context r9) {
        /*
            java.lang.String r2 = android.os.Build.BRAND
            java.lang.String r1 = r2.toLowerCase()
            java.lang.String r0 = "oppo"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            r7 = 0
            if (r0 == 0) goto L2f
            android.content.pm.PackageManager r1 = r9.getPackageManager()
            java.lang.String r0 = "com.oppo.feature.screen.heteromorphism"
            boolean r0 = r1.hasSystemFeature(r0)
        L19:
            r6 = 1
            if (r0 != 0) goto Le8
            java.lang.String r1 = r2.toLowerCase()
            java.lang.String r0 = "vivo"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            java.lang.String r5 = "c.s.a.u.aw.ap.con1.all2"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            if (r0 == 0) goto L63
            goto L31
        L2f:
            r0 = 0
            goto L19
        L31:
            java.lang.String r0 = "android.util.FtFeature"
            java.lang.Class r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L5a
            java.lang.String r2 = "isFeatureSupport"
            java.lang.Class[] r1 = new java.lang.Class[r6]     // Catch: java.lang.Exception -> L5a
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L5a
            r1[r7] = r0     // Catch: java.lang.Exception -> L5a
            java.lang.reflect.Method r2 = r8.getDeclaredMethod(r2, r1)     // Catch: java.lang.Exception -> L5a
            java.lang.Object[] r1 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L5a
            r0 = 32
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L5a
            r1[r7] = r0     // Catch: java.lang.Exception -> L5a
            java.lang.Object r0 = r2.invoke(r8, r1)     // Catch: java.lang.Exception -> L5a
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L5a
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L5a
            if (r0 != 0) goto Le8
            goto L63
        L5a:
            r1 = move-exception
            java.lang.String r0 = "isvivcon19scr"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L63:
            java.lang.String r2 = "ishuacon19scr"
            java.lang.String r0 = android.os.Build.BRAND
            java.lang.String r1 = r0.toLowerCase()
            java.lang.String r0 = "huawei"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto L90
            java.lang.String r0 = "honor"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto L90
        L7b:
            int r0 = LIZ(r9)
            if (r0 == r6) goto Le8
            boolean r0 = LIZIZ(r9)
            if (r0 != 0) goto Le8
            if (r9 == 0) goto Le9
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 27
            if (r1 < r0) goto Le9
            goto Lc4
        L90:
            java.lang.ClassLoader r1 = r9.getClassLoader()     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> Lb1 java.lang.NoSuchMethodException -> Lb6 java.lang.ClassNotFoundException -> Lbd
            java.lang.String r0 = "com.huawei.android.util.HwNotchSizeUtil"
            java.lang.Class r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(r1, r0)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> Lb1 java.lang.NoSuchMethodException -> Lb6 java.lang.ClassNotFoundException -> Lbd
            java.lang.String r1 = "hasNotchInScreen"
            java.lang.Class[] r0 = new java.lang.Class[r7]     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> Lb1 java.lang.NoSuchMethodException -> Lb6 java.lang.ClassNotFoundException -> Lbd
            java.lang.reflect.Method r1 = r8.getMethod(r1, r0)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> Lb1 java.lang.NoSuchMethodException -> Lb6 java.lang.ClassNotFoundException -> Lbd
            java.lang.Object[] r0 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> Lb1 java.lang.NoSuchMethodException -> Lb6 java.lang.ClassNotFoundException -> Lbd
            java.lang.Object r0 = r1.invoke(r8, r0)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> Lb1 java.lang.NoSuchMethodException -> Lb6 java.lang.ClassNotFoundException -> Lbd
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> Lb1 java.lang.NoSuchMethodException -> Lb6 java.lang.ClassNotFoundException -> Lbd
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> Lb1 java.lang.NoSuchMethodException -> Lb6 java.lang.ClassNotFoundException -> Lbd
            if (r0 != 0) goto Le8
            goto L7b
        Lb1:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r2, r3, r4)     // Catch: java.lang.Throwable -> L7b
            goto L7b
        Lb6:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NoSuchMethodException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r2, r0, r4)     // Catch: java.lang.Throwable -> L7b
            goto L7b
        Lbd:
            r1 = move-exception
            java.lang.String r0 = "java/lang/ClassNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r2, r0, r4)     // Catch: java.lang.Throwable -> L7b
            goto L7b
        Lc4:
            android.content.res.Resources r6 = r9.getResources()     // Catch: java.lang.Exception -> Le1
            java.lang.String r2 = "config_mainBuiltInDisplayCutout"
            java.lang.String r1 = "string"
            java.lang.String r0 = "android"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(r6, r2, r1, r0)     // Catch: java.lang.Exception -> Le1
            if (r0 <= 0) goto Le9
            java.lang.String r0 = r6.getString(r0)     // Catch: java.lang.Exception -> Le1
            if (r0 == 0) goto Le9
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> Le1
            if (r0 != 0) goto Le9
            goto Le8
        Le1:
            r1 = move-exception
            java.lang.String r0 = "iscutou"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            return r7
        Le8:
            r7 = 1
        Le9:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1546660qF3.LIZJ(android.content.Context):boolean");
    }
}
