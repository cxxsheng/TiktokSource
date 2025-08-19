package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0jSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286070jSk {
    public static boolean LIZ;

    public static JSONObject LIZ(C1286080jSl c1286080jSl) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            long j = c1286080jSl.LIZ;
            if (j != -1) {
                jSONObject2.put("launch_perf_gc_count", j);
            }
            long j2 = c1286080jSl.LIZIZ;
            if (j2 != -1) {
                jSONObject2.put("launch_perf_gc_time", j2);
            }
            long j3 = c1286080jSl.LIZJ;
            if (j3 != -1) {
                jSONObject2.put("launch_perf_block_gc_count", j3);
            }
            long j4 = c1286080jSl.LIZLLL;
            if (j4 != -1) {
                jSONObject2.put("launch_perf_block_gc_time", j4);
            }
            double d = c1286080jSl.LJII;
            if (d != -1.0d) {
                jSONObject2.put("launch_perf_iowait_time", d);
            }
            double d2 = c1286080jSl.LJIIIIZZ;
            if (d2 != -1.0d) {
                jSONObject2.put("launch_perf_runnable_time", d2);
            }
            double d3 = c1286080jSl.LJIIIZ;
            if (d3 != -1.0d) {
                jSONObject2.put("launch_perf_sleep_time", d3);
            }
            long j5 = c1286080jSl.LJIIJJI;
            if (j5 != -1) {
                jSONObject2.put("launch_perf_minfor_fault", j5);
            }
            long j6 = c1286080jSl.LJIIL;
            if (j6 != -1) {
                jSONObject2.put("launch_perf_major_fault", j6);
            }
            double d4 = c1286080jSl.LJ;
            if (d4 != -1.0d) {
                jSONObject2.put("launch_perf_cpu_time", d4);
            }
            long j7 = c1286080jSl.LJFF;
            if (j7 != -1) {
                jSONObject2.put("launch_perf_voluntary_switches", j7);
            }
            long j8 = c1286080jSl.LJI;
            if (j8 != -1) {
                jSONObject2.put("launch_perf_involuntary_switches", j8);
            }
            long j9 = c1286080jSl.LJIILIIL;
            if (j9 != -1) {
                jSONObject2.put("launch_perf_all_thread_count", j9);
            }
            long j10 = c1286080jSl.LJIIJ;
            if (j10 != -1) {
                jSONObject2.put("launch_perf_binder_time", j10);
            }
            jSONObject.put("list_data", jSONObject2);
            List<String> list = c1286080jSl.LJIILJJIL;
            if (list != null && !list.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("current_thread_list", jSONArray);
            }
            jSONObject.toString();
            ApmContext.isDebugMode();
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.lau.LaunchDataReport", "pacper2d", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            th.getLocalizedMessage();
            return null;
        }
    }
}
