package X;

import android.app.ActivityManager;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.service.IPerfService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C452150HhS {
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
        extraInfo.setHashTokenValue(1003968494);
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

    public static boolean LIZLLL(Context context) {
        Boolean boolValueOf;
        if (C440580H9h.LIZ()) {
            return C709802j7.LIZJ(context);
        }
        Boolean bool = C452160HhT.LIZ;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        if (context != null) {
            try {
                IPerfService.Companion.getClass();
                if (IPerfService.Companion.LIZ().isAppAttachCostOptEnable(context)) {
                    boolValueOf = Boolean.valueOf(IPerfService.Companion.LIZ().isMainProcess());
                } else {
                    boolValueOf = Boolean.valueOf(context.getPackageName().equals(LIZJ(context)));
                }
                C452160HhT.LIZ = boolValueOf;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.ut.pro97", "com_bytedance_ies_safemode_SmartProtected_utils_ProcessUtils$Companion__isMainProcess$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        Boolean bool2 = C452160HhT.LIZ;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return true;
    }

    public static int LIZIZ(Context cxt) {
        Intrinsics.checkNotNullParameter(cxt, "cxt");
        try {
            Object systemService = cxt.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningAppProcessInfo> listLIZ = LIZ((ActivityManager) systemService);
            Intrinsics.checkNotNullExpressionValue(listLIZ, "getRunningAppProcesses(...)");
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listLIZ) {
                if (Intrinsics.areEqual("com.ss.android.ugc.aweme", runningAppProcessInfo.processName) || Intrinsics.areEqual("com.ss.android.ugc.aweme.lite", runningAppProcessInfo.processName) || Intrinsics.areEqual("com.ss.android.ugc.live", runningAppProcessInfo.processName)) {
                    LLog.LIZ("FastBoot_ProcessUtils", "main process pid is " + runningAppProcessInfo.pid, new Object[0]);
                    return runningAppProcessInfo.pid;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sa.sm.ut.pro97", "gmaiprpid", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("FastBoot_ProcessUtils", th, "getMainProcessPid failed ", new Object[0]);
        }
        LLog.LIZ("FastBoot_ProcessUtils", "not found main process pid -1", new Object[0]);
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(android.content.Context r20) {
        /*
            int r0 = android.os.Process.myPid()
            java.lang.String r1 = "activity"
            r2 = r20
            java.lang.Object r7 = r2.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.app.ActivityManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r1)
            android.app.ActivityManager r7 = (android.app.ActivityManager) r7
            r2 = 101303(0x18bb7, float:1.41956E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7)
            r11 = 0
            if (r1 != 0) goto L79
            java.lang.Object[] r8 = new java.lang.Object[r11]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7, r8)
            if (r1 != 0) goto L79
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "()Ljava/util/List;"
            r10.<init>(r11, r1)
            r1 = -358609586(0xffffffffeaa00d4e, float:-9.674548E25)
            r10.setHashTokenValue(r1)
            r10.psm = r11
            r4 = 101303(0x18bb7, float:1.41956E-40)
            java.lang.String r5 = "android/app/ActivityManager"
            java.lang.String r6 = "getRunningAppProcesses"
            java.lang.String r9 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L61
            java.lang.String r5 = "android/app/ActivityManager"
            java.lang.String r6 = "getRunningAppProcesses"
            java.lang.Object r9 = r2.getReturnValue()
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r2.getReturnValue()
            java.util.List r1 = (java.util.List) r1
        L5d:
            r4 = 0
            if (r1 != 0) goto L7e
            return r4
        L61:
            java.util.List r1 = r7.getRunningAppProcesses()
            java.lang.String r14 = "android/app/ActivityManager"
            java.lang.String r15 = "getRunningAppProcesses"
            r20 = 1
            r12 = r3
            r13 = r4
            r16 = r7
            r17 = r8
            r18 = r1
            r19 = r10
            r12.postInvoke(r13, r14, r15, r16, r17, r18, r19, r20)
            goto L5d
        L79:
            java.util.List r1 = r7.getRunningAppProcesses()
            goto L5d
        L7e:
            java.util.Iterator r2 = r1.iterator()
        L82:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto Laf
            java.lang.Object r3 = r2.next()
            android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3
            int r1 = r3.pid
            if (r1 != r0) goto L82
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "process name is "
            r1.append(r0)
            java.lang.String r0 = r3.processName
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object[] r1 = new java.lang.Object[r11]
            java.lang.String r0 = "FastBoot_ProcessUtils"
            com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog.LIZ(r0, r2, r1)
            java.lang.String r0 = r3.processName
            return r0
        Laf:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C452150HhS.LIZJ(android.content.Context):java.lang.String");
    }
}
