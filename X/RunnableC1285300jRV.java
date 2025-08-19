package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.data.type.ExceptionLogData;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.0jRV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1285300jRV implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        final C1284640jQR c1284640jQRLIZJ = C1284640jQR.LIZJ();
        c1284640jQRLIZJ.getClass();
        final long jUptimeMillis = SystemClock.uptimeMillis();
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jQS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1284640jQR c1284640jQR = c1284640jQRLIZJ;
                long j = jUptimeMillis;
                c1284640jQR.getClass();
                try {
                    String strLIZLLL = C1286040jSh.LIZLLL(0L, j);
                    if (!TextUtils.isEmpty(strLIZLLL)) {
                        JSONObject jSONObjectDumpInfos = PerfMonitorManager.getInstance().dumpInfos();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("is_main_process", ApmContext.isMainProcess());
                        jSONObject.put("block_duration", 5000L);
                        jSONObject.put("stack", strLIZLLL);
                        jSONObject.put("stack_key", "1048574\n");
                        jSONObject.put(Scene.SCENE_SERVICE, "anr");
                        jSONObject.put("cost_time", 5000L);
                        jSONObject.put("method_time", 5000L);
                        jSONObject.put("message", "anr");
                        jSONObject.put("event_type", "lag_drop_frame");
                        JSONObject jSONObjectLIZJ = C0HTA.LIZ().LIZJ(true);
                        jSONObjectLIZJ.put("crash_section", ApmContext.getTimeRange(System.currentTimeMillis()));
                        jSONObjectLIZJ.put("trace_type", "ANR");
                        jSONObject.put("custom", jSONObjectDumpInfos);
                        jSONObject.put("filters", jSONObjectLIZJ);
                        C1284700jQX.LJI().LIZIZ(new ExceptionLogData("drop_frame_stack", jSONObject));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm.blo.StackThread", "reportPerfInfo", "java/lang/Throwable", ProfileManager.VERSION);
                }
                Iterator<ExceptionLogData> it = c1284640jQRLIZJ.LJIIJJI.iterator();
                while (it.hasNext()) {
                    ExceptionLogData next = it.next();
                    try {
                        JSONObjectProtectorUtils.getJSONObject(next.LIZIZ, "filters").put("before_anr", "true");
                        next.LIZJ = true;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.apm.blo.StackThread$5", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    C1284700jQX.LJI().LIZIZ(next);
                }
                c1284640jQRLIZJ.LJIIJJI.clear();
            }
        });
    }
}
