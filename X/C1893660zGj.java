package X;

import android.os.Build;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;
import java.util.Locale;

/* renamed from: X.0zGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893660zGj {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final C1893050zFk LIZJ;

    static {
        if ("VIVO".equals(Build.BRAND.toUpperCase(Locale.ROOT))) {
            LIZJ = new C1893050zFk() { // from class: X.0zGi
                /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
                @Override // X.C1893050zFk
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.String LIZ(android.content.Context r14) {
                    /*
                        r13 = this;
                        java.lang.String r10 = "java/lang/Exception"
                        java.lang.String r9 = "java/lang/ClassNotFoundException"
                        java.lang.String r8 = "c.s.a.u.aw.ut.sys10"
                        java.lang.String r7 = "1"
                        boolean r0 = X.C1893660zGj.LIZ
                        if (r0 != 0) goto L61
                        java.lang.String r3 = "gromve"
                        r12 = 0
                        java.lang.String r2 = "android.os.FtBuild"
                        java.lang.String r1 = "getRomVersion"
                        java.lang.Object[] r0 = new java.lang.Object[r12]     // Catch: java.lang.Exception -> L20 java.lang.ClassNotFoundException -> L25
                        java.lang.Object r0 = X.C1893660zGj.LIZ(r2, r1, r0)     // Catch: java.lang.Exception -> L20 java.lang.ClassNotFoundException -> L25
                        java.lang.Float r0 = (java.lang.Float) r0     // Catch: java.lang.Exception -> L20 java.lang.ClassNotFoundException -> L25
                        float r11 = r0.floatValue()     // Catch: java.lang.Exception -> L20 java.lang.ClassNotFoundException -> L25
                        goto L2b
                    L20:
                        r0 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r8, r3, r10, r7)
                        goto L29
                    L25:
                        r0 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r8, r3, r9, r7)
                    L29:
                        r11 = 1075838976(0x40200000, float:2.5)
                    L2b:
                        java.lang.String r6 = "isexp16"
                        java.lang.String r5 = "no"
                        r4 = 1
                        java.lang.String r3 = "android.os.SystemProperties"
                        java.lang.String r2 = "get"
                        r0 = 2
                        java.lang.Object[] r1 = new java.lang.Object[r0]     // Catch: java.lang.ClassNotFoundException -> L45 java.lang.Exception -> L4a
                        java.lang.String r0 = "ro.vivo.product.overseas"
                        r1[r12] = r0     // Catch: java.lang.ClassNotFoundException -> L45 java.lang.Exception -> L4a
                        r1[r4] = r5     // Catch: java.lang.ClassNotFoundException -> L45 java.lang.Exception -> L4a
                        java.lang.Object r0 = X.C1893660zGj.LIZ(r3, r2, r1)     // Catch: java.lang.ClassNotFoundException -> L45 java.lang.Exception -> L4a
                        java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.ClassNotFoundException -> L45 java.lang.Exception -> L4a
                        r5 = r0
                        goto L4e
                    L45:
                        r0 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r8, r6, r9, r7)
                        goto L4e
                    L4a:
                        r0 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r8, r6, r10, r7)
                    L4e:
                        java.lang.String r0 = "yes"
                        boolean r0 = r0.equals(r5)
                        if (r0 != 0) goto L5d
                        r0 = 1080452710(0x40666666, float:3.6)
                        int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                        if (r0 < 0) goto L5f
                    L5d:
                        X.C1893660zGj.LIZIZ = r4
                    L5f:
                        X.C1893660zGj.LIZ = r4
                    L61:
                        boolean r0 = X.C1893660zGj.LIZIZ
                        if (r0 == 0) goto L80
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = android.os.Environment.DIRECTORY_DCIM
                        java.io.File r0 = android.os.Environment.getExternalStoragePublicDirectory(r0)
                        java.lang.String r0 = r0.getAbsolutePath()
                        r1.append(r0)
                        java.lang.String r0 = "/Camera/"
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        return r0
                    L80:
                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory()
                        r2.append(r0)
                        android.content.res.Resources r1 = r14.getResources()
                        r0 = 2131855234(0x7f118782, float:1.9344166E38)
                        java.lang.String r0 = r1.getString(r0)
                        r2.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1893650zGi.LIZ(android.content.Context):java.lang.String");
                }
            };
        } else {
            LIZJ = new C1893050zFk();
        }
    }

    public static Object LIZ(String str, String str2, Object... objArr) throws NoSuchMethodException, SecurityException {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        Class<?>[] clsArr = new Class[objArr.length];
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            clsArr[i] = objArr[i].getClass();
        }
        Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(str2, clsArr);
        method.setAccessible(true);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, objArr);
    }
}
