package X;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ihE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256610ihE {
    public static List<ApplicationExitInfo> LIZ;
    public static boolean LIZIZ;

    public static ApplicationExitInfo LIZJ() {
        List listLIZ;
        if (Build.VERSION.SDK_INT >= 30 && (listLIZ = LIZ()) != null && !listLIZ.isEmpty()) {
            return (ApplicationExitInfo) ((ArrayList) listLIZ).get(0);
        }
        return null;
    }

    public static int LIZLLL() {
        ApplicationExitInfo applicationExitInfoLIZJ;
        if (Build.VERSION.SDK_INT >= 30 && (applicationExitInfoLIZJ = LIZJ()) != null) {
            return applicationExitInfoLIZJ.getReason();
        }
        return 0;
    }

    public static long LJ() {
        long jLIZIZ = LIZIZ();
        if (jLIZIZ > 0) {
            long jLJII = MLConstants.LJII();
            if (jLJII > 0) {
                return Math.abs(jLJII - jLIZIZ);
            }
            return -1L;
        }
        return -1L;
    }

    public static long LIZIZ() {
        ApplicationExitInfo applicationExitInfoLIZJ;
        long timestamp;
        if (Build.VERSION.SDK_INT >= 30 && (applicationExitInfoLIZJ = LIZJ()) != null) {
            long jCurrentTimeMillis = MLConstants.LIZ;
            if (jCurrentTimeMillis > 0) {
                timestamp = applicationExitInfoLIZJ.getTimestamp();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
                timestamp = applicationExitInfoLIZJ.getTimestamp();
            }
            return jCurrentTimeMillis - timestamp;
        }
        return -1L;
    }

    public static List LIZ() {
        if (Build.VERSION.SDK_INT >= 30 && !LIZIZ) {
            LIZIZ = true;
            try {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Object systemService = applicationContext.getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) systemService).getHistoricalProcessExitReasons(applicationContext.getPackageName(), 0, 30);
                Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
                if (true ^ historicalProcessExitReasons.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    String processName = Application.getProcessName();
                    for (ApplicationExitInfo applicationExitInfo : historicalProcessExitReasons) {
                        if (applicationExitInfo != null && Intrinsics.areEqual(applicationExitInfo.getProcessName(), processName)) {
                            arrayList.add(applicationExitInfo);
                        }
                    }
                    LIZ = arrayList;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.ut.mlp1", "ghis3prexirea14", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return LIZ;
    }
}
