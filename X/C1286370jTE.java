package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jTE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286370jTE {
    public static long LIZ = 0;
    public static long LIZIZ = 0;
    public static long LIZJ = 0;
    public static long LIZLLL = 0;
    public static long LJ = 0;
    public static long LJFF = 0;
    public static long LJI = 0;
    public static long LJII = 0;
    public static long LJIIIIZZ = 0;
    public static long LJIIIZ = 0;
    public static long LJIIJ = 0;
    public static long LJIIJJI = 0;
    public static long LJIIL = 0;
    public static boolean LJIILIIL = false;
    public static String LJIILJJIL = null;
    public static long LJIILL = 15000;

    public static JSONArray LIZ() {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("module_name", "base");
        jSONObject.put("span_name", "app_constructor");
        jSONObject.put("start", LIZ);
        jSONObject.put("end", LIZIZ);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("module_name", "base");
        jSONObject2.put("span_name", "app_attachBaseContext");
        jSONObject2.put("start", LIZJ);
        jSONObject2.put("end", LIZLLL);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("module_name", "base");
        jSONObject3.put("span_name", "app_onCreate");
        jSONObject3.put("start", LJ);
        jSONObject3.put("end", LJFF);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("module_name", "base");
        jSONObject4.put("span_name", "activity_onCreate");
        jSONObject4.put("start", LJI);
        jSONObject4.put("end", LJII);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("module_name", "base");
        jSONObject5.put("span_name", "activity_onResume");
        jSONObject5.put("start", LJIIJ);
        jSONObject5.put("end", LJIIJJI);
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("module_name", "base");
        jSONObject6.put("span_name", "activity_onStart");
        jSONObject6.put("start", LJIIIIZZ);
        jSONObject6.put("end", LJIIIZ);
        if (LJIIL > 0) {
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("module_name", "base");
            jSONObject7.put("span_name", "activity_onWindowFocusChanged");
            jSONObject7.put("start", LJIIL);
            jSONArray.put(jSONObject7);
        }
        jSONArray.put(jSONObject);
        jSONArray.put(jSONObject2);
        jSONArray.put(jSONObject3);
        jSONArray.put(jSONObject4);
        jSONArray.put(jSONObject5);
        jSONArray.put(jSONObject6);
        return jSONArray;
    }

    public static void LIZIZ() {
        try {
            if (ApmContext.getLaunchMode() == -1) {
                ApmContext.isDebugMode();
                return;
            }
            long j = LJIIL - LIZ;
            if (j > 0 && j <= LJIILL) {
                JSONArray jSONArrayLIZ = LIZ();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "launch_stats");
                jSONObject.put("start", LIZ);
                jSONObject.put("end", LJIIL);
                jSONObject.put("spans", jSONArrayLIZ);
                jSONObject.put("collect_from", 1);
                jSONObject.put("page_name", LJIILJJIL);
                jSONObject.put("launch_mode", ApmContext.getLaunchMode());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("trace", jSONObject);
                if (ApmContext.isDebugMode()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("auto span: ");
                    sb.append(jSONObject);
                    StringBuilderCache.release(sb);
                    ApmContext.isDebugMode();
                }
                C1284700jQX.LJI().LIZIZ(new PerfData("start_trace", "", null, null, jSONObject2));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.tracing.AutoLaunchTraceHelper", "reportStats", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
