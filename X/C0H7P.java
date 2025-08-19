package X;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: X.0H7P, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7P {
    public static final int LIZ = Process.myPid();
    public static volatile String LIZIZ;

    public static String LIZ(Context context) throws IOException {
        String strLIZIZ;
        if (LIZIZ != null) {
            return LIZIZ;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            strLIZIZ = Application.getProcessName();
        } else {
            strLIZIZ = null;
        }
        if (TextUtils.isEmpty(strLIZIZ)) {
            try {
                strLIZIZ = LIZIZ(context);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ja.com.pro28", "getProcessName", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (TextUtils.isEmpty(strLIZIZ)) {
            strLIZIZ = "";
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("/proc/");
                sb.append(Process.myPid());
                sb.append("/cmdline");
                BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(StringBuilderCache.release(sb))));
                strLIZIZ = bufferedReader.readLine().trim();
                bufferedReader.close();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ja.com.pro28", "getProcessNameSecure", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LIZIZ = strLIZIZ;
        return strLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(android.content.Context r12) {
        /*
            int r0 = android.os.Process.myPid()
            java.lang.String r1 = "activity"
            java.lang.Object r8 = r12.getSystemService(r1)
            android.app.ActivityManager r8 = (android.app.ActivityManager) r8
            java.lang.String r1 = ""
            if (r8 != 0) goto L11
            return r1
        L11:
            r4 = 101303(0x18bb7, float:1.41956E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            if (r2 != 0) goto L6c
            r3 = 0
            java.lang.Object[] r9 = new java.lang.Object[r3]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r2 != 0) goto L6c
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "()Ljava/util/List;"
            r11.<init>(r3, r2)
            r2 = -292980652(0xffffffffee897854, float:-2.1272457E28)
            r11.setHashTokenValue(r2)
            r11.psm = r3
            r5 = 101303(0x18bb7, float:1.41956E-40)
            java.lang.String r6 = "android/app/ActivityManager"
            java.lang.String r7 = "getRunningAppProcesses"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r3 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto L5f
            java.lang.String r6 = "android/app/ActivityManager"
            java.lang.String r7 = "getRunningAppProcesses"
            java.lang.Object r10 = r3.getReturnValue()
            r12 = 0
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r10 = r3.getReturnValue()
            java.util.List r10 = (java.util.List) r10
        L5c:
            if (r10 != 0) goto L71
            return r1
        L5f:
            java.util.List r10 = r8.getRunningAppProcesses()
            java.lang.String r6 = "android/app/ActivityManager"
            java.lang.String r7 = "getRunningAppProcesses"
            r12 = 1
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L5c
        L6c:
            java.util.List r10 = r8.getRunningAppProcesses()
            goto L5c
        L71:
            java.util.Iterator r4 = r10.iterator()
        L75:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L88
            java.lang.Object r3 = r4.next()
            android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3
            int r2 = r3.pid
            if (r2 != r0) goto L75
            java.lang.String r1 = r3.processName
            goto L75
        L88:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H7P.LIZIZ(android.content.Context):java.lang.String");
    }
}
