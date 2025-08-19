package X;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Comparator;
import java.util.List;

/* renamed from: X.0if8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255310if8 {
    public static volatile boolean LIZ;
    public static volatile Object LIZIZ = new Object();
    public static List<ApplicationExitInfo> LIZJ = null;

    public static String LIZLLL(int i) {
        switch (i) {
            case 1:
                return "WAIT FOR DEBUGGER";
            case 2:
                return "TOO MANY CACHED PROCS";
            case 3:
                return "TOO MANY EMPTY PROCS";
            case 4:
                return "TRIM EMPTY";
            case 5:
                return "LARGE CACHED";
            case 6:
                return "MEMORY PRESSURE";
            case 7:
                return "EXCESSIVE CPU USAGE";
            case 8:
                return "SYSTEM UPDATE_DONE";
            case 9:
                return "KILL ALL FG";
            case 10:
                return "KILL ALL BG EXCEPT";
            case 11:
                return "KILL UID";
            case 12:
                return "KILL PID";
            case 13:
                return "INVALID START";
            case 14:
                return "INVALID STATE";
            case 15:
                return "IMPERCEPTIBLE";
            case 16:
                return "REMOVE LRU";
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return "ISOLATED NOT NEEDED";
            case 18:
                return "CACHED IDLE FORCED APP STANDBY";
            case 19:
                return "FREEZER BINDER IOCTL";
            case 20:
                return "FREEZER BINDER TRANSACTION";
            case 21:
                return "FORCE STOP";
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return "REMOVE TASK";
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return "STOP APP";
            case 24:
                return "KILL BACKGROUND";
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return "PACKAGE UPDATE";
            default:
                return "UNKNOWN";
        }
    }

    public static boolean LIZ() {
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    public static List<ApplicationExitInfo> LIZIZ() {
        List<ApplicationExitInfo> list;
        Context contextLJ;
        ActivityManager activityManager;
        if (LIZ() && (contextLJ = C1264990iuk.LJ()) != null && (activityManager = (ActivityManager) contextLJ.getSystemService("activity")) != null) {
            if (LIZ) {
                list = LIZJ;
            } else {
                synchronized (LIZIZ) {
                    if (!LIZ) {
                        List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(contextLJ.getPackageName(), 0, 0);
                        LIZJ = historicalProcessExitReasons;
                        historicalProcessExitReasons.sort(new Comparator<ApplicationExitInfo>() { // from class: X.0if9
                            @Override // java.util.Comparator
                            public final int compare(ApplicationExitInfo applicationExitInfo, ApplicationExitInfo applicationExitInfo2) {
                                long timestamp = applicationExitInfo2.getTimestamp() - applicationExitInfo.getTimestamp();
                                if (timestamp > 0) {
                                    return 1;
                                }
                                if (timestamp == 0) {
                                    return 0;
                                }
                                return -1;
                            }
                        });
                    }
                    LIZ = true;
                }
                list = LIZJ;
            }
        } else {
            list = null;
        }
        if (list == null) {
            return null;
        }
        return list;
    }

    public static String LIZJ(long j) {
        try {
            long j2 = j / 1024;
            if (j2 >= 1) {
                if (j2 <= 30) {
                    return "[1~30MB]";
                }
                if (j2 <= 60) {
                    return "(30~100MB]";
                }
                if (j2 <= 100) {
                    return "(60~100MB]";
                }
                if (j2 <= 200) {
                    return "(100~150MB]";
                }
                if (j2 <= 300) {
                    return "(200~300MB]";
                }
                if (j2 <= 400) {
                    return "(300~400MB]";
                }
                if (j2 <= 500) {
                    return "(400~500MB]";
                }
                if (j2 <= 600) {
                    return "(500~600MB]";
                }
                if (j2 <= 700) {
                    return "(600~700MB]";
                }
                if (j2 <= 800) {
                    return "(700~800MB]";
                }
                if (j2 <= 900) {
                    return "(800~900MB]";
                }
                if (j2 <= 1000) {
                    return "(900~1000MB]";
                }
                if (j2 <= 1500) {
                    return "(1GB~1.5GB]";
                }
                if (j2 <= 2000) {
                    return "(1.5GB~2GB]";
                }
                if (j2 <= PageSessionHandleDelay.DEFAULT) {
                    return "(2GB~3GB]";
                }
                if (j2 <= 4000) {
                    return "(3GB~4GB]";
                }
                if (j2 <= 6000) {
                    return "(4GB~6GB]";
                }
                if (j2 <= 8000) {
                    return "(6GB~8GB]";
                }
                return ">8G";
            }
            return "<1MB";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.AppExitInfoUtils", "memValueToRange", "java/lang/Throwable", ProfileManager.VERSION);
            return "invalid";
        }
    }
}
