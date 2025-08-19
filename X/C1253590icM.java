package X;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0icM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253590icM {
    public static volatile boolean LIZIZ;
    public static final C1253590icM LIZJ = new C1253590icM();
    public static List<ApplicationExitInfo> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public final void LIZIZ(Context context) {
        List<ApplicationExitInfo> listEmptyList;
        if (LIZIZ) {
            return;
        }
        synchronized (this) {
            if (LIZIZ) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                listEmptyList = LIZ(context);
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            LIZ = listEmptyList;
            LIZIZ = true;
        }
    }

    public static List LIZ(Context context) {
        List<ApplicationExitInfo> listEmptyList;
        Object systemService = context.getSystemService("activity");
        if (!(systemService instanceof ActivityManager)) {
            systemService = null;
        }
        ActivityManager activityManager = (ActivityManager) systemService;
        try {
            if (Build.VERSION.SDK_INT < 30 || activityManager == null || (listEmptyList = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 20)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.exit_info.ProcessExitInfoHelper", "getProcessExitInfoList", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.w("ProcessExitInfoHelper", "getProcessExitInfoList error", th);
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Logger.LIZJ.i("ProcessExitInfoHelper", "getProcessLastQuitReason() called, processExitInfoList = " + listEmptyList);
        return listEmptyList;
    }
}
