package X;

import android.text.TextUtils;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.data.type.ExceptionLogData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.LockMonitorManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.perf.monitor.EvilMethodTracer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jQT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class RunnableC1284660jQT implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public boolean b;
    public final long[] c;
    public final long d;
    public final long e;
    public final long f;
    public final String g;
    public final String h;
    public final String i = UserBox.TYPE;
    public final long j;
    public final C1284820jQj k;
    public final C1249460iVh[] l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3125m;
    public final Map<String, String> n;

    /* JADX WARN: Type inference failed for: r0v56, types: [X.0jUR] */
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        try {
            LinkedList linkedList = new LinkedList();
            long[] jArr = this.c;
            if (jArr.length > 0) {
                C1287190jUY.LJFF(jArr, linkedList, this.f);
                C1287190jUY.LJI(linkedList, new Object() { // from class: X.0jUR
                });
            }
            if (linkedList.size() > 2) {
                StringBuilder sb = new StringBuilder();
                long jMax = Math.max(this.e, C1287190jUY.LJ(linkedList, sb));
                Object objLIZJ = C1287190jUY.LIZJ(linkedList);
                JSONObject jSONObject = new JSONObject();
                String string = sb.toString();
                C1284820jQj c1284820jQj = this.k;
                if (c1284820jQj != null) {
                    String str = this.i;
                    if (!TextUtils.isEmpty(str)) {
                        c1284820jQj.LJIIL = str;
                    }
                    if (!TextUtils.isEmpty(string)) {
                        c1284820jQj.LJIIJJI = string;
                    }
                }
                jSONObject.put("stack", string);
                jSONObject.put("stack_key", objLIZJ);
                jSONObject.put(Scene.SCENE_SERVICE, this.g);
                jSONObject.put("cost_time", jMax);
                jSONObject.put("cpu_cost", this.d);
                jSONObject.put("method_time", jMax);
                PerfMonitorManager perfMonitorManager = PerfMonitorManager.getInstance();
                long j = this.f;
                JSONObject jSONObjectDumpInfos = perfMonitorManager.dumpInfos(j - this.e, j);
                long j2 = this.f;
                jSONObjectDumpInfos.put("lock_monitor", LockMonitorManager.dumpLockInfo(j2 - this.e, j2));
                int i = C1286040jSh.LIZ;
                long j3 = this.f;
                String strLIZLLL = C1286040jSh.LIZLLL(j3 - this.e, j3);
                if (EvilMethodTracer.isReportBecauseOfANR) {
                    strLIZLLL = C0HKU.LIZ(new C0HKV(strLIZLLL, jMax));
                    C0HKU.LIZ.clear();
                    EvilMethodTracer.isReportBecauseOfANR = false;
                } else {
                    C0HKU.LIZIZ(new C0HKV(strLIZLLL, jMax));
                }
                jSONObjectDumpInfos.put("evil_method", strLIZLLL);
                jSONObject.put("message", C1276860jDt.LIZ(this.h));
                jSONObject.put("timestamp", this.f);
                jSONObject.put("event_type", "lag_drop_frame");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("crash_section", ApmContext.getTimeRange(this.j));
                jSONObject2.put("block_frame", String.valueOf(this.b));
                jSONObject2.put("block_input", String.valueOf(this.a));
                jSONObject2.put("trace_type", "message");
                Map<String, String> map = this.n;
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry<String, String> entry : this.n.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                }
                if (EvilMethodTracer.isEvilMethodExtInfoEnable) {
                    jSONObjectDumpInfos.put("dmt_stack_completion", C1249460iVh.LIZ(this.l));
                    jSONObject2.put("has_dmt_stack_completion", String.valueOf(!((ArrayList) r2).isEmpty()));
                }
                jSONObject.put("custom", jSONObjectDumpInfos);
                jSONObject.put("filters", jSONObject2);
                ExceptionLogData exceptionLogData = new ExceptionLogData("drop_frame_stack", jSONObject);
                if (this.f3125m) {
                    exceptionLogData.LIZJ = true;
                }
                C1284700jQX.LJI().LIZIZ(exceptionLogData);
                EvilMethodTracer.reportEvilMethod("evil_method_end");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.per1.mon.EvilMethodTracer$AnalyseTask", "analyse", "java/lang/Exception", ProfileManager.VERSION);
            EvilMethodTracer.reportEvilMethod("evil_method_analyse_exception");
        }
    }

    public RunnableC1284660jQT(String str, long[] jArr, long j, long j2, long j3, String str2, long j4, C1284820jQj c1284820jQj, boolean z, Map map) {
        this.g = str;
        this.e = j2;
        this.d = j;
        this.c = jArr;
        this.f = j3;
        this.h = str2;
        this.j = j4;
        this.k = c1284820jQj;
        this.f3125m = z;
        this.n = map;
    }

    public RunnableC1284660jQT(String str, long[] jArr, long j, long j2, long j3, String str2, long j4, C1284820jQj c1284820jQj, C1249460iVh[] c1249460iVhArr, boolean z, Map map) {
        this.g = str;
        this.e = j2;
        this.d = j;
        this.c = jArr;
        this.f = j3;
        this.h = str2;
        this.j = j4;
        this.k = c1284820jQj;
        this.l = c1249460iVhArr;
        this.f3125m = z;
        this.n = map;
    }
}
