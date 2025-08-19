package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.selector.strategy.IGearStrategyListener;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IKX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IKX {
    public IGearStrategyListener LIZ;
    public Object LIZIZ;
    public final String LIZJ = "";
    public final Map<Integer, Object> LIZLLL = Collections.synchronizedMap(new HashMap());
    public final Map<String, String> LJ = new HashMap();
    public String LJFF;

    public final IGearStrategyListener LIZJ() {
        return this.LIZ;
    }

    public final Map<String, String> LJI() {
        return this.LJ;
    }

    public final Object LJIIIZ() {
        return this.LIZIZ;
    }

    public final void LJIIJ() throws NumberFormatException {
        float f;
        JSONObject jSONObjectOptJSONObject = null;
        String strLJIIIIZZ = LJIIIIZZ(3, null, false);
        if (TextUtils.isEmpty(strLJIIIIZZ)) {
            return;
        }
        synchronized (C0IKX.class) {
            C0IKX c0ikx = C0IKW.LIZ;
            if (strLJIIIIZZ != null && TextUtils.equals(strLJIIIIZZ, c0ikx.LJFF)) {
                TTVideoEngineLog.d("TTVideoEngine.GearStrategy", "global parsed already");
                return;
            }
            if (TextUtils.equals(this.LJFF, strLJIIIIZZ)) {
                TTVideoEngineLog.d("TTVideoEngine.GearStrategy", "parsed already");
                return;
            }
            this.LJFF = strLJIIIIZZ;
            try {
                jSONObjectOptJSONObject = new JSONObject(strLJIIIIZZ).optJSONObject("vod_strategy_select_bitrate");
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parse success ");
                    sb.append(strLJIIIIZZ);
                    TTVideoEngineLog.d("TTVideoEngine.GearStrategy", StringBuilderCache.release(sb));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.sel.str.gea2", "pa", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("parse error ");
                    sb2.append(strLJIIIIZZ);
                    TTVideoEngineLog.d("TTVideoEngine.GearStrategy", StringBuilderCache.release(sb2));
                }
            }
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            if (jSONObjectOptJSONObject.has("strategy_type")) {
                LJIIL(1, jSONObjectOptJSONObject.optInt("strategy_type", -1));
            }
            if (jSONObjectOptJSONObject.has("strategy_module")) {
                LJIIL(2, jSONObjectOptJSONObject.optInt("strategy_module", -1));
            }
            if (jSONObjectOptJSONObject.has("switch_cs_model")) {
                LJIIL(44, jSONObjectOptJSONObject.optInt("switch_cs_model", 1));
            }
            if (jSONObjectOptJSONObject.has("fixed_level")) {
                LJIIL(45, jSONObjectOptJSONObject.optInt("fixed_level", 2));
            }
            if (jSONObjectOptJSONObject.has("startup_model")) {
                LJIIL(46, jSONObjectOptJSONObject.optInt("startup_model", 0));
            }
            if (jSONObjectOptJSONObject.has("startup_bandwidth_parameter")) {
                String strOptString = jSONObjectOptJSONObject.optString("startup_bandwidth_parameter");
                if (!TextUtils.isEmpty(strOptString)) {
                    try {
                        f = Float.parseFloat(strOptString);
                    } catch (NumberFormatException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.tt.ut.tth", "safpafl", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    this.LIZLLL.put(47, Float.valueOf(f));
                } else {
                    f = 0.9f;
                    this.LIZLLL.put(47, Float.valueOf(f));
                }
            }
            if (jSONObjectOptJSONObject.has("startup_first_param_str")) {
                LJIIJJI(TTHelper.LJJ(0.0d, "startup_first_param_str", jSONObjectOptJSONObject), 48);
            }
            if (jSONObjectOptJSONObject.has("startup_second_param_str")) {
                LJIIJJI(TTHelper.LJJ(2.67952228E-5d, "startup_second_param_str", jSONObjectOptJSONObject), 49);
            }
            if (jSONObjectOptJSONObject.has("startup_third_param_str")) {
                LJIIJJI(TTHelper.LJJ(0.151840652d, "startup_third_param_str", jSONObjectOptJSONObject), 50);
            }
            if (jSONObjectOptJSONObject.has("startup_fourth_param_str")) {
                LJIIJJI(TTHelper.LJJ(69.0106422d, "startup_fourth_param_str", jSONObjectOptJSONObject), 51);
            }
            if (jSONObjectOptJSONObject.has("startup_use_cache")) {
                LJIIL(52, jSONObjectOptJSONObject.optInt("startup_use_cache", 0));
            }
            if (jSONObjectOptJSONObject.has("flow_json")) {
                LJIILL(53, jSONObjectOptJSONObject.optString("flow_json"));
            }
            if (jSONObjectOptJSONObject.has("preload_json")) {
                LJIILL(54, jSONObjectOptJSONObject.optString("preload_json"));
            }
            if (jSONObjectOptJSONObject.has("startup_json")) {
                LJIILL(55, jSONObjectOptJSONObject.optString("startup_json"));
            }
            if (jSONObjectOptJSONObject.has("abr_pool_enable")) {
                LJIIL(56, jSONObjectOptJSONObject.optInt("abr_pool_enable", 0));
            }
            if (jSONObjectOptJSONObject.has("startup_algo_type")) {
                LJIIL(16, jSONObjectOptJSONObject.optInt("startup_algo_type", 0));
            }
            if (jSONObjectOptJSONObject.has("startup_speed_type")) {
                LJIIL(9, jSONObjectOptJSONObject.optInt("startup_speed_type", 4));
            }
            if (jSONObjectOptJSONObject.has("wifi_default_resolution_index")) {
                LJIIL(17, jSONObjectOptJSONObject.optInt("wifi_default_resolution_index", -1));
            }
            if (jSONObjectOptJSONObject.has("wifi_max_resolution_index")) {
                LJIIL(21, jSONObjectOptJSONObject.optInt("wifi_max_resolution_index", -1));
            }
            if (jSONObjectOptJSONObject.has("cellular_max_resolution_index")) {
                LJIIL(19, jSONObjectOptJSONObject.optInt("cellular_max_resolution_index", -1));
            }
            if (jSONObjectOptJSONObject.has("wifi_default_resolution_quality")) {
                LJIILL(18, jSONObjectOptJSONObject.optString("wifi_default_resolution_quality"));
            }
            if (jSONObjectOptJSONObject.has("wifi_max_resolution_quality")) {
                LJIILL(22, jSONObjectOptJSONObject.optString("wifi_max_resolution_quality"));
            }
            if (jSONObjectOptJSONObject.has("cellular_max_resolution_quality")) {
                LJIILL(20, jSONObjectOptJSONObject.optString("cellular_max_resolution_quality"));
            }
            if (jSONObjectOptJSONObject.has("startup_narrow_screen_use_width")) {
                LJIIL(31, jSONObjectOptJSONObject.optInt("startup_narrow_screen_use_width", 0));
            }
        }
    }

    public final int LIZLLL(int i) {
        return LJ(i, -1, true);
    }

    public final String LJII(int i) {
        return LJIIIIZZ(i, null, true);
    }

    public final float LIZIZ(boolean z) {
        C0IKX c0ikx;
        Object obj = this.LIZLLL.get(47);
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        if (!z || (c0ikx = C0IKW.LIZ) == this) {
            return -1.0f;
        }
        return c0ikx.LIZIZ(false);
    }

    public final void LJIIJJI(double d, int i) {
        this.LIZLLL.put(Integer.valueOf(i), Double.valueOf(d));
    }

    public final void LJIIL(int i, int i2) {
        this.LIZLLL.put(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final void LJIILL(int i, String str) {
        this.LIZLLL.put(Integer.valueOf(i), str);
    }

    public final Object LJFF(int i, boolean z) {
        C0IKX c0ikx;
        Object obj = this.LIZLLL.get(Integer.valueOf(i));
        if (obj != null) {
            return obj;
        }
        if (!z || (c0ikx = C0IKW.LIZ) == this) {
            return null;
        }
        return c0ikx.LJFF(i, false);
    }

    public final void LJIILIIL(int i, int i2) {
        if (!this.LIZLLL.containsKey(Integer.valueOf(i))) {
            this.LIZLLL.put(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public final void LJIILJJIL(int i, Object obj) {
        if (!this.LIZLLL.containsKey(Integer.valueOf(i))) {
            this.LIZLLL.put(Integer.valueOf(i), obj);
        }
    }

    public final void LJIILLIIL(int i, String str) {
        if (!this.LIZLLL.containsKey(Integer.valueOf(i))) {
            this.LIZLLL.put(Integer.valueOf(i), str);
        }
    }

    public final double LIZ(int i, boolean z) {
        C0IKX c0ikx;
        Object obj = this.LIZLLL.get(Integer.valueOf(i));
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (!z || (c0ikx = C0IKW.LIZ) == this) {
            return -1.0d;
        }
        return c0ikx.LIZ(i, false);
    }

    public final String LJIIIIZZ(int i, String str, boolean z) {
        C0IKX c0ikx;
        Object obj = this.LIZLLL.get(Integer.valueOf(i));
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!z || (c0ikx = C0IKW.LIZ) == this) {
            return str;
        }
        return c0ikx.LJIIIIZZ(i, str, false);
    }

    public final int LJ(int i, int i2, boolean z) {
        C0IKX c0ikx;
        Object obj = this.LIZLLL.get(Integer.valueOf(i));
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!z || (c0ikx = C0IKW.LIZ) == this) {
            return i2;
        }
        return c0ikx.LJ(i, i2, false);
    }
}
