package X;

import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0zXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1904310zXu {
    public final String LIZ;
    public final HashMap<String, Long> LIZIZ;

    public C1904310zXu(String str) {
        this.LIZ = str;
        new HashMap();
        this.LIZIZ = new HashMap<>();
    }

    public final void LIZ(String str) {
        if (str != null && this.LIZIZ.containsKey(str)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.LIZIZ.get(str);
            if (l != null) {
                long jLongValue = jCurrentTimeMillis - l.longValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("resource_url", str);
                jSONObject.put("lottie_url", str);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("cost", jLongValue);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("virtual_aid", this.LIZ);
                HybridMultiMonitor.getInstance().customReport(str, "", "lottie_fetch_total_cost", jSONObject, jSONObject2, null, jSONObject3, 2);
            }
        }
    }

    public final void LIZIZ(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", ProfileManager.VERSION);
        jSONObject.put("resource_url", str2);
        jSONObject.put("lottie_url", str);
        jSONObject.put("message", str3);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("virtual_aid", this.LIZ);
        HybridMultiMonitor.getInstance().customReport(str, "", "lottie_fetch_error", jSONObject, null, null, jSONObject2, 2);
    }

    public final void LIZJ(String str, String str2, Float f, Float f2, Float f3, Float f4, Boolean bool) throws JSONException {
        if (!Intrinsics.areEqual(f, 0.0f)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bid", str2);
            jSONObject.put("lottie_src", str);
            jSONObject.put("loop", String.valueOf(bool));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("frame_rate", f2);
            jSONObject2.put("frame_num", f3);
            jSONObject2.put("real_frame", f);
            jSONObject2.put("ideal_time", f4);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("virtual_aid", this.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lottieUrl is ");
            sb.append(str);
            sb.append(", bid is ");
            sb.append(str2);
            sb.append(", realFrame is ");
            sb.append(f);
            LLog.d("byted-lottie", StringBuilderCache.release(sb));
            HybridMultiMonitor.getInstance().customReport(str, "", "lottie_animation_performance", jSONObject, jSONObject2, null, jSONObject3, 2);
        }
    }
}
