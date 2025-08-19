package X;

import android.app.ActivityManager;
import android.content.Context;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0H7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440040H7f {
    public static String LIZ;
    public static final List<String> LIZIZ = new CopyOnWriteArrayList();

    public static List LIZ(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(301270386);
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

    public static boolean LIZJ(Context context) throws IOException {
        if (C440580H9h.LIZ()) {
            return C709802j7.LIZJ(context);
        }
        String strLIZIZ = LIZIZ(context);
        if (strLIZIZ != null && !strLIZIZ.contains(Constants.COLON_SEPARATOR) && strLIZIZ.equals(context.getPackageName())) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(Context context) throws IOException {
        String strLIZIZ = LIZIZ(context);
        if (strLIZIZ == null) {
            return false;
        }
        if (strLIZIZ.contains(":plugin")) {
            return true;
        }
        Iterator it = ((CopyOnWriteArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            if (strLIZIZ.matches((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(4:38|6|(3:9|(3:41|11|12)(1:42)|7)|40)|15|(2:34|16)|(6:36|17|(2:18|(1:20)(1:43))|21|(1:23)|24)|32|27|28|29) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(android.content.Context r5) throws java.io.IOException {
        /*
            java.lang.String r0 = X.C440040H7f.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb
            java.lang.String r0 = X.C440040H7f.LIZ
            return r0
        Lb:
            int r3 = android.os.Process.myPid()     // Catch: java.lang.Exception -> L34
            java.lang.String r0 = "activity"
            java.lang.Object r0 = r5.getSystemService(r0)     // Catch: java.lang.Exception -> L34
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0     // Catch: java.lang.Exception -> L34
            java.util.List r0 = LIZ(r0)     // Catch: java.lang.Exception -> L34
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L34
        L1f:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto L38
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L34
            android.app.ActivityManager$RunningAppProcessInfo r1 = (android.app.ActivityManager.RunningAppProcessInfo) r1     // Catch: java.lang.Exception -> L34
            int r0 = r1.pid     // Catch: java.lang.Exception -> L34
            if (r0 != r3) goto L1f
            java.lang.String r0 = r1.processName     // Catch: java.lang.Exception -> L34
            X.C440040H7f.LIZ = r0     // Catch: java.lang.Exception -> L34
            return r0
        L34:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L38:
            r5 = 0
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L95
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L95
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L95
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = "/proc/"
            r1.append(r0)     // Catch: java.lang.Throwable -> L95
            int r0 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L95
            r1.append(r0)     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = "/cmdline"
            r1.append(r0)     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L95
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = "iso-8859-1"
            r3.<init>(r2, r0)     // Catch: java.lang.Throwable -> L95
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L95
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L96
            r3.<init>()     // Catch: java.lang.Throwable -> L96
        L68:
            int r0 = r4.read()     // Catch: java.lang.Throwable -> L96
            if (r0 <= 0) goto L73
            char r0 = (char) r0     // Catch: java.lang.Throwable -> L96
            r3.append(r0)     // Catch: java.lang.Throwable -> L96
            goto L68
        L73:
            boolean r0 = com.bytedance.mira.log.MiraLogger.LIZ     // Catch: java.lang.Throwable -> L96
            if (r0 == 0) goto L90
            java.lang.String r2 = "Process"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = "get processName = "
            r1.append(r0)     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L96
            r1.append(r0)     // Catch: java.lang.Throwable -> L96
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L96
            com.bytedance.mira.log.MiraLogger.LIZ(r2, r0)     // Catch: java.lang.Throwable -> L96
        L90:
            java.lang.String r5 = r3.toString()     // Catch: java.lang.Throwable -> L96
            goto L98
        L95:
            r4 = r5
        L96:
            if (r4 == 0) goto L9b
        L98:
            r4.close()     // Catch: java.lang.Exception -> L9b
        L9b:
            X.C440040H7f.LIZ = r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C440040H7f.LIZIZ(android.content.Context):java.lang.String");
    }
}
