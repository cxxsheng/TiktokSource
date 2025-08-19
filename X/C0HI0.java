package X;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HI0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HI0 {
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
        extraInfo.setHashTokenValue(736826973);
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

    public static boolean LIZIZ(Application application) {
        String processName;
        boolean zEquals;
        Intrinsics.checkNotNullParameter(application, "application");
        String str = "";
        if (Build.VERSION.SDK_INT < 28) {
            processName = "";
        } else {
            processName = Application.getProcessName();
        }
        C1501000p3P.LJ("interactive_init", "getCurrentProcessNameByApplication", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("processName", processName)));
        Intrinsics.checkNotNullExpressionValue(processName, "processName");
        if (processName.length() == 0) {
            try {
                int iMyPid = Process.myPid();
                Object systemService = application.getApplicationContext().getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                List<ActivityManager.RunningAppProcessInfo> listLIZ = LIZ((ActivityManager) systemService);
                if (listLIZ != null) {
                    String str2 = "";
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listLIZ) {
                        if (runningAppProcessInfo.pid == iMyPid) {
                            str2 = runningAppProcessInfo.processName;
                            Intrinsics.checkNotNullExpressionValue(str2, "process.processName");
                        }
                    }
                    str = str2;
                }
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.b.int1.gam.ba.ut.pro28", "getCurrentProcessName", "java/lang/NullPointerException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCurrentProcessName err:");
                sb.append(e.getMessage());
                C1501000p3P.LIZIZ("interactive_init", StringBuilderCache.release(sb), null);
            }
            processName = str;
        }
        String packageName = application.getApplicationContext().getPackageName();
        if (LoaderUtils.INSTANCE.isNotNullOrEmpty(processName)) {
            zEquals = packageName.equals(processName);
        } else {
            zEquals = false;
        }
        C1501000p3P.LJ("interactive_init", "isMainProcess", MapsKt__MapsKt.mapOf(TuplesKt.to("isMainProcess", Boolean.valueOf(zEquals)), TuplesKt.to("curProcessName", processName)));
        return zEquals;
    }
}
