package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.SLEventType;
import com.ss.android.agilelogger.ALog;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305731F6y {
    public static void LIZ(SLEventType eventType, Map result) {
        String str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(result, "result");
        switch (C2377711Hvi.LIZ[eventType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "bd_hybrid_monitor_p_zero";
                break;
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                str = "bd_hybrid_monitor_p_one";
                break;
            default:
                str = "bd_hybrid_monitor_normal";
                break;
        }
        String msg = C1F6D.LIZJ(result);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.d("SLMonitor report: ", msg);
        ApmAgent.monitorCommonLog(str, new JSONObject(result));
        Iterator<C1F70> it = C2305671F6s.LJI.LIZLLL.iterator();
        while (it.hasNext()) {
            C1F70 next = it.next();
            try {
                C1GX7.LIZ(eventType);
                next.LIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sal1.ann1.APMReporter", "r", "java/lang/Throwable", ProfileManager.VERSION);
                C1F6G c1f6g = C1F6A.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SLMonitorReportListener error: ");
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                sb.append(message);
                c1f6g.LIZ("SLMonitor", StringBuilderCache.release(sb));
            }
        }
    }
}
