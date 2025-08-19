package X;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11f1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19596811f1 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Activity LIZIZ() {
        return HostProxy.getHostService().getHostAppService().getResumedActivity();
    }

    public static Activity LIZLLL() {
        return HostProxy.getHostService().getHostAppService().getValidTopActivity();
    }

    @JvmStatic
    public static final String LIZJ(FragmentActivity activity) {
        Object objCreateFailure;
        ActivityManager.RecentTaskInfo taskInfo;
        ComponentName componentName;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Object obj = null;
        try {
            ActivityManager.AppTask appTaskLIZ = LIZ(activity);
            if (appTaskLIZ != null && (taskInfo = appTaskLIZ.getTaskInfo()) != null && (componentName = taskInfo.topActivity) != null) {
                objCreateFailure = componentName.getClassName();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.act52", "getTopActivityNameInCurrentTask", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    @JvmStatic
    public static final ActivityManager.AppTask LIZ(FragmentActivity activity) {
        ActivityManager activityManager;
        List<ActivityManager.AppTask> appTasks;
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            Object systemService = activity.getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                activityManager = (ActivityManager) systemService;
            } else {
                activityManager = null;
            }
            if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
                for (ActivityManager.AppTask appTask : appTasks) {
                    if (Build.VERSION.SDK_INT < 29) {
                        if (appTask.getTaskInfo().id != -1 && appTask.getTaskInfo().id == activity.getTaskId()) {
                            z = true;
                        }
                        z = false;
                    } else if (appTask.getTaskInfo().isRunning && appTask.getTaskInfo().taskId == activity.getTaskId()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        return appTask;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.act52", "getAppTask", "java/lang/Throwable", ProfileManager.VERSION);
            C1EWE.LIZLLL("ActivityUtil", "fail to get task of activity: " + activity, th);
        }
        return null;
    }
}
