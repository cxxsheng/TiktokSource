package X;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0H7W, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7W {
    public static String LIZ;
    public static String LIZIZ;
    public static Boolean LIZJ;

    public static List LIZIZ(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(1797604388);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    public static String LJI() {
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) {
                return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.ut.ToolUtils", "gcuprnabacth", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return null;
    }

    public static String LIZLLL() throws IOException {
        BufferedReader bufferedReader;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/cmdline");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb)), "iso-8859-1"));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i = bufferedReader.read();
                    if (i > 0) {
                        sb2.append((char) i);
                    } else {
                        String string = sb2.toString();
                        try {
                            bufferedReader.close();
                            return string;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sy.v4.ut.ToolUtils", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                            return string;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.sy.v4.ut.ToolUtils", "gcur1prnafpro16", "java/lang/Throwable", ProfileManager.VERSION);
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        return null;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.sy.v4.ut.ToolUtils", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static String LJ(Context context) {
        String str;
        String str2 = LIZIZ;
        if (!StringUtils.isEmpty(str2)) {
            return str2;
        }
        String strLIZJ = LIZJ(context);
        if (!TextUtils.equals(strLIZJ, context.getPackageName()) && strLIZJ.contains(Constants.COLON_SEPARATOR)) {
            str = strLIZJ.split(Constants.COLON_SEPARATOR)[1];
        } else {
            str = "";
        }
        LIZIZ = str;
        return str;
    }

    public static boolean LJII(Context context) {
        Boolean bool = LIZJ;
        if (bool != null) {
            return bool.booleanValue();
        }
        String strLIZJ = LIZJ(context);
        boolean z = false;
        if (strLIZJ != null) {
            if (strLIZJ.contains(Constants.COLON_SEPARATOR)) {
                return false;
            }
            if (strLIZJ.equals(context.getPackageName())) {
                z = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        LIZJ = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static synchronized String LIZJ(Context context) {
        String processName;
        if (!TextUtils.isEmpty(LIZ)) {
            return LIZ;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                processName = Application.getProcessName();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sy.v4.ut.ToolUtils", "gcuprnabapp2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            processName = null;
        }
        LIZ = processName;
        if (!TextUtils.isEmpty(processName)) {
            return LIZ;
        }
        String strLJI = LJI();
        LIZ = strLJI;
        if (!TextUtils.isEmpty(strLJI)) {
            return LIZ;
        }
        String strLIZLLL = LIZLLL();
        LIZ = strLIZLLL;
        if (!TextUtils.isEmpty(strLIZLLL)) {
            return LIZ;
        }
        String strLJFF = LJFF(context);
        LIZ = strLJFF;
        return strLJFF;
    }

    public static boolean LJIIIIZZ(Context context) {
        try {
            List listLIZIZ = LIZIZ((ActivityManager) context.getSystemService("activity"));
            String packageName = context.getPackageName();
            if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                Iterator it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    if (packageName.equals(((ActivityManager.RunningAppProcessInfo) it.next()).processName)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.ut.ToolUtils", "isMainProcessAlive", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJFF(android.content.Context r13) {
        /*
            r4 = 0
            if (r13 != 0) goto L4
            return r4
        L4:
            int r0 = android.os.Process.myPid()
            java.lang.String r1 = "activity"
            java.lang.Object r9 = r13.getSystemService(r1)
            android.app.ActivityManager r9 = (android.app.ActivityManager) r9
            r3 = 101303(0x18bb7, float:1.41956E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9)
            if (r1 != 0) goto L81
            r2 = 0
            java.lang.Object[] r10 = new java.lang.Object[r2]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9, r10)
            if (r1 != 0) goto L81
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "()Ljava/util/List;"
            r12.<init>(r2, r1)
            r1 = 2065324869(0x7b1a5b45, float:8.014649E35)
            r12.setHashTokenValue(r1)
            r12.psm = r2
            r6 = 101303(0x18bb7, float:1.41956E-40)
            java.lang.String r7 = "android/app/ActivityManager"
            java.lang.String r8 = "getRunningAppProcesses"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r2 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L74
            java.lang.String r7 = "android/app/ActivityManager"
            java.lang.String r8 = "getRunningAppProcesses"
            java.lang.Object r11 = r2.getReturnValue()
            r13 = 0
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r11 = r2.getReturnValue()
            java.util.List r11 = (java.util.List) r11
        L5b:
            if (r11 == 0) goto L86
            java.util.Iterator r3 = r11.iterator()
        L61:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L86
            java.lang.Object r2 = r3.next()
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2
            int r1 = r2.pid
            if (r1 != r0) goto L61
            java.lang.String r0 = r2.processName
            return r0
        L74:
            java.util.List r11 = r9.getRunningAppProcesses()
            java.lang.String r7 = "android/app/ActivityManager"
            java.lang.String r8 = "getRunningAppProcesses"
            r13 = 1
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L5b
        L81:
            java.util.List r11 = r9.getRunningAppProcesses()
            goto L5b
        L86:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H7W.LJFF(android.content.Context):java.lang.String");
    }

    public static void LIZ(String str, Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        new StringBuilder(str);
        str.indexOf(63);
        NetworkUtils.format(arrayList, "UTF-8");
    }
}
