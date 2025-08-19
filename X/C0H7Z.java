package X;

import android.app.Application;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;

/* renamed from: X.0H7Z, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7Z {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static String LIZJ;

    public static String LIZJ() {
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) {
                return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.la.all5", "gcuprnabacth", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039 A[Catch: all -> 0x0077, TryCatch #0 {, blocks: (B:8:0x000a, B:10:0x0012, B:13:0x0016, B:15:0x001c, B:19:0x0031, B:21:0x0039, B:22:0x003c, B:24:0x0048, B:27:0x004c, B:29:0x0058, B:32:0x005c, B:17:0x0022), top: B:46:0x000a, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[Catch: all -> 0x0077, TryCatch #0 {, blocks: (B:8:0x000a, B:10:0x0012, B:13:0x0016, B:15:0x001c, B:19:0x0031, B:21:0x0039, B:22:0x003c, B:24:0x0048, B:27:0x004c, B:29:0x0058, B:32:0x005c, B:17:0x0022), top: B:46:0x000a, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL() {
        /*
            boolean r0 = X.C0H7Z.LIZ
            if (r0 == 0) goto L7
            boolean r0 = X.C0H7Z.LIZIZ
            return r0
        L7:
            java.lang.Class<X.0H7Z> r5 = X.C0H7Z.class
            monitor-enter(r5)
            java.lang.String r0 = X.C0H7Z.LIZJ     // Catch: java.lang.Throwable -> L77
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L77
            if (r0 != 0) goto L16
            java.lang.String r2 = X.C0H7Z.LIZJ     // Catch: java.lang.Throwable -> L77
            monitor-exit(r5)
            goto L65
        L16:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L77
            r0 = 28
            if (r1 < r0) goto L30
            java.lang.String r0 = android.app.Application.getProcessName()     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L77
            goto L31
        L21:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.all.la.all5"
            java.lang.String r0 = "gcuprnabapp2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)     // Catch: java.lang.Throwable -> L77
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L77
        L30:
            r0 = 0
        L31:
            X.C0H7Z.LIZJ = r0     // Catch: java.lang.Throwable -> L77
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L77
            if (r0 != 0) goto L3c
            java.lang.String r2 = X.C0H7Z.LIZJ     // Catch: java.lang.Throwable -> L77
            goto L64
        L3c:
            java.lang.String r0 = LIZJ()     // Catch: java.lang.Throwable -> L77
            X.C0H7Z.LIZJ = r0     // Catch: java.lang.Throwable -> L77
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L77
            if (r0 != 0) goto L4c
            java.lang.String r2 = X.C0H7Z.LIZJ     // Catch: java.lang.Throwable -> L77
            monitor-exit(r5)
            goto L65
        L4c:
            java.lang.String r0 = LIZ()     // Catch: java.lang.Throwable -> L77
            X.C0H7Z.LIZJ = r0     // Catch: java.lang.Throwable -> L77
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L77
            if (r0 != 0) goto L5c
            java.lang.String r2 = X.C0H7Z.LIZJ     // Catch: java.lang.Throwable -> L77
            monitor-exit(r5)
            goto L65
        L5c:
            java.lang.String r2 = LIZIZ()     // Catch: java.lang.Throwable -> L77
            X.C0H7Z.LIZJ = r2     // Catch: java.lang.Throwable -> L77
            monitor-exit(r5)
            goto L65
        L64:
            monitor-exit(r5)
        L65:
            r1 = 1
            if (r2 == 0) goto L72
            java.lang.String r0 = "diskclean"
            boolean r0 = r2.endsWith(r0)
            if (r0 == 0) goto L72
            X.C0H7Z.LIZIZ = r1
        L72:
            X.C0H7Z.LIZ = r1
            boolean r0 = X.C0H7Z.LIZIZ
            return r0
        L77:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H7Z.LIZLLL():boolean");
    }

    public static String LIZ() throws IOException {
        BufferedReader bufferedReader;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/cmdline");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb)), "iso-8859-1"));
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                int i = bufferedReader.read();
                if (i <= 0) {
                    break;
                }
                sb2.append((char) i);
            }
            if (C0HZA.LIZ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("get processName = ");
                sb3.append(sb2.toString());
                C0HZA.LIZIZ("Process", StringBuilderCache.release(sb3));
            }
            String string = sb2.toString();
            try {
                bufferedReader.close();
                return string;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.all.la.all5", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                return string;
            }
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.all.la.all5", "gcur1prnafpro16", "java/lang/Throwable", ProfileManager.VERSION);
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                    return null;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.all.la.all5", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ() {
        /*
            int r0 = android.os.Process.myPid()
            android.app.Application r2 = X.C0HAY.LIZ
            java.lang.String r1 = "activity"
            java.lang.Object r7 = r2.getSystemService(r1)
            android.app.ActivityManager r7 = (android.app.ActivityManager) r7
            r3 = 101303(0x18bb7, float:1.41956E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r1 != 0) goto L7f
            r2 = 0
            java.lang.Object[] r8 = new java.lang.Object[r2]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r1 != 0) goto L7f
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "()Ljava/util/List;"
            r10.<init>(r2, r1)
            r1 = -1149346157(0xffffffffbb7e5e93, float:-0.0038813695)
            r10.setHashTokenValue(r1)
            r10.psm = r2
            r4 = 101303(0x18bb7, float:1.41956E-40)
            java.lang.String r5 = "android/app/ActivityManager"
            java.lang.String r6 = "getRunningAppProcesses"
            java.lang.String r9 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L72
            java.lang.String r5 = "android/app/ActivityManager"
            java.lang.String r6 = "getRunningAppProcesses"
            java.lang.Object r9 = r2.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r9 = r2.getReturnValue()
            java.util.List r9 = (java.util.List) r9
        L59:
            if (r9 == 0) goto L84
            java.util.Iterator r3 = r9.iterator()
        L5f:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L84
            java.lang.Object r2 = r3.next()
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2
            int r1 = r2.pid
            if (r1 != r0) goto L5f
            java.lang.String r0 = r2.processName
            return r0
        L72:
            java.util.List r9 = r7.getRunningAppProcesses()
            java.lang.String r5 = "android/app/ActivityManager"
            java.lang.String r6 = "getRunningAppProcesses"
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L59
        L7f:
            java.util.List r9 = r7.getRunningAppProcesses()
            goto L59
        L84:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H7Z.LIZIZ():java.lang.String");
    }
}
