package X;

import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXK, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXK extends BaseNativeInfo {
    public double LIZ;
    public double LIZIZ;
    public double LIZJ;
    public double LIZLLL;
    public double LJ;
    public double LJFF;
    public double LJI;
    public double LJII;
    public double LJIIIIZZ;
    public double LJIIIZ;
    public C2338151GXq LJIIJ;
    public JSONObject LJIIJJI;
    public int LJIIL;
    public final long LJIILIIL;
    public Map<String, Object> LJIILJJIL;

    public C1GXK() {
        super("performance");
        this.LJIILIIL = System.currentTimeMillis();
    }

    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set lynx_state = ");
        sb.append(i);
        MonitorLog.i("LynxState", StringBuilderCache.release(sb));
        this.LJIIL = i;
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jsonObj) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        JsonUtils.deepCopy(jsonObj, this.LJIIJJI);
        JsonUtils.safePut(jsonObj, "fp", Double.valueOf(this.LIZ));
        JsonUtils.safePut(jsonObj, "fmp", Double.valueOf(this.LIZIZ));
        JsonUtils.safePut(jsonObj, "tti", Double.valueOf(this.LIZJ));
        JsonUtils.safePut(jsonObj, "Layout", Double.valueOf(this.LIZLLL));
        JsonUtils.safePut(jsonObj, "render_page", Double.valueOf(this.LJIIIZ));
        JsonUtils.safePut(jsonObj, "Diff_root_create", Double.valueOf(this.LJ));
        JsonUtils.safePut(jsonObj, "Diff_same_root", Double.valueOf(this.LJFF));
        JsonUtils.safePut(jsonObj, "tasm_binary_decode", Double.valueOf(this.LJII));
        JsonUtils.safePut(jsonObj, "tasm_end_decode_finish_load_template", Double.valueOf(this.LJI));
        JsonUtils.safePut(jsonObj, "tasm_finish_load_template", Double.valueOf(this.LJIIIIZZ));
        JsonUtils.safePut(jsonObj, "state", this.LJIIL);
        JsonUtils.safePut(jsonObj, "report_ts", this.LJIILIIL);
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> map = this.LJIILJJIL;
        Object obj7 = null;
        if (map != null && map.get("metrics") != null) {
            Map<String, Object> map2 = this.LJIILJJIL;
            if (map2 != null) {
                obj6 = map2.get("metrics");
            } else {
                obj6 = null;
            }
            JsonUtils.safePut(jSONObject, "metrics", JsonUtils.safeToJsonOb(String.valueOf(obj6)));
        }
        Map<String, Object> map3 = this.LJIILJJIL;
        if (map3 != null && map3.get("setup_timing") != null) {
            Map<String, Object> map4 = this.LJIILJJIL;
            if (map4 != null) {
                obj5 = map4.get("setup_timing");
            } else {
                obj5 = null;
            }
            JsonUtils.safePut(jSONObject, "setup_timing", JsonUtils.safeToJsonOb(String.valueOf(obj5)));
        }
        Map<String, Object> map5 = this.LJIILJJIL;
        if (map5 != null && map5.get("update_timings") != null) {
            Map<String, Object> map6 = this.LJIILJJIL;
            if (map6 != null) {
                obj4 = map6.get("update_timings");
            } else {
                obj4 = null;
            }
            JsonUtils.safePut(jSONObject, "update_timings", JsonUtils.safeToJsonOb(String.valueOf(obj4)));
        }
        Map<String, Object> map7 = this.LJIILJJIL;
        if (map7 != null && map7.get("extra_timing") != null) {
            Map<String, Object> map8 = this.LJIILJJIL;
            if (map8 != null) {
                obj3 = map8.get("extra_timing");
            } else {
                obj3 = null;
            }
            JsonUtils.safePut(jSONObject, "extra_timing", JsonUtils.safeToJsonOb(String.valueOf(obj3)));
        }
        Map<String, Object> map9 = this.LJIILJJIL;
        if (map9 != null && map9.get("thread_strategy") != null) {
            Map<String, Object> map10 = this.LJIILJJIL;
            if (map10 != null) {
                obj2 = map10.get("thread_strategy");
            } else {
                obj2 = null;
            }
            JsonUtils.safePut(jSONObject, "thread_strategy", obj2);
        }
        Map<String, Object> map11 = this.LJIILJJIL;
        if (map11 != null) {
            obj = map11.get("url");
        } else {
            obj = null;
        }
        if (String.valueOf(obj).length() > 0) {
            Map<String, Object> map12 = this.LJIILJJIL;
            if (map12 != null) {
                obj7 = map12.get("url");
            }
            JsonUtils.safePut(jSONObject, "url", obj7);
        }
        JsonUtils.deepCopy(jsonObj, jSONObject);
        C2338151GXq c2338151GXq = this.LJIIJ;
        if (c2338151GXq != null) {
            c2338151GXq.fillInJsonObject(jsonObj);
        }
    }
}
