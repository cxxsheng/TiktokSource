package X;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446230nd4 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Context context) {
        Integer numValueOf;
        Object next;
        if (context == null) {
            context = C442650HHg.LIZ();
        }
        try {
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) systemService).getHistoricalProcessExitReasons(context.getPackageName(), 0, 5);
            Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
            Iterator<T> it = historicalProcessExitReasons.iterator();
            while (true) {
                numValueOf = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((ApplicationExitInfo) next).getProcessName(), context.getPackageName())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) next;
            if (applicationExitInfo != null) {
                numValueOf = Integer.valueOf(applicationExitInfo.getReason());
            }
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return "unknown";
            }
            if (numValueOf != null && numValueOf.intValue() == 3) {
                return "low memory";
            }
            if (numValueOf != null && numValueOf.intValue() == 4) {
                return "crash";
            }
            if (numValueOf != null && numValueOf.intValue() == 5) {
                return "native crash";
            }
            if (numValueOf != null && numValueOf.intValue() == 6) {
                return "anr";
            }
            if (numValueOf != null && numValueOf.intValue() == 10) {
                return "user request";
            }
            if (numValueOf != null && numValueOf.intValue() == 8) {
                return "permission change";
            }
            if (numValueOf != null && numValueOf.intValue() == 9) {
                return "excessive resource usage";
            }
            if (numValueOf != null && numValueOf.intValue() == 11) {
                return "user stopped";
            }
            if (numValueOf != null && numValueOf.intValue() == 12) {
                return "dependency died";
            }
            if (numValueOf != null && numValueOf.intValue() == 13) {
                return "other";
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                return "exit self";
            }
            if (numValueOf != null && numValueOf.intValue() == 2) {
                return "signal";
            }
            if (numValueOf != null && numValueOf.intValue() == 7) {
                return "initial failure";
            }
            if (applicationExitInfo != null) {
                String string = Integer.valueOf(applicationExitInfo.getReason()).toString();
                if (string != null) {
                    return string;
                }
            }
            return "unknown";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.ut.lin20", "glasapp2exii", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LinkCrashUtils", th);
            return "unknown";
        }
    }
}
