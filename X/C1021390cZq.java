package X;

import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFallbackAB;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021390cZq {
    public final AbstractC1021420cZt LIZ;
    public final ConcurrentHashMap<String, Long> LIZIZ;

    public final long LIZIZ() {
        AbstractC1021420cZt abstractC1021420cZt = this.LIZ;
        if (abstractC1021420cZt instanceof C1021440cZv) {
            return ((C1021440cZv) abstractC1021420cZt).LIZLLL;
        }
        if (abstractC1021420cZt instanceof C1021460cZx) {
            return ((C1021460cZx) abstractC1021420cZt).LIZLLL;
        }
        throw new NoWhenBranchMatchedException();
    }

    public C1021390cZq(AbstractC1021420cZt commonMetric) {
        Intrinsics.checkNotNullParameter(commonMetric, "commonMetric");
        this.LIZ = commonMetric;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    public final Map<String, Object> LIZ(C1021060cZJ entity, boolean z, boolean z2, long j, long j2) throws JSONException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Long lValueOf = Long.valueOf(j);
        if (lValueOf != null) {
            lValueOf.longValue();
            this.LIZIZ.put("timestamp_component_show_start", lValueOf);
        }
        Long lValueOf2 = Long.valueOf(j2);
        if (lValueOf2 != null) {
            lValueOf2.longValue();
            this.LIZIZ.put("timestamp_component_show_end", lValueOf2);
        }
        AbstractC1021420cZt abstractC1021420cZt = this.LIZ;
        if (abstractC1021420cZt instanceof C1021440cZv) {
            C1021440cZv c1021440cZv = (C1021440cZv) abstractC1021420cZt;
            if (C1021550ca6.LIZ(entity)) {
                str2 = "red_dot_cache_component_show_time";
            } else if (C1021550ca6.LIZIZ(entity)) {
                str2 = "bubble_cache_component_show_time";
            } else {
                return MapsKt__MapsKt.emptyMap();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration_total", j2 - c1021440cZv.LIZLLL);
            jSONObject.put("duration_data_process", j - c1021440cZv.LIZLLL);
            jSONObject.put("duration_show", j2 - j);
            if (z2) {
                long jLIZIZ = C1BXN.LIZIZ.LIZIZ();
                jSONObject.put("timestamp_cold_launch", jLIZIZ);
                jSONObject.put("timestamp_homepage_first_visible", AbstractC1021420cZt.LIZIZ);
                jSONObject.put("duration_cold_launch_show", j2 - jLIZIZ);
            }
            for (Map.Entry<String, Long> entry : c1021440cZv.LIZ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue().longValue());
            }
            for (Map.Entry<String, Long> entry2 : this.LIZIZ.entrySet()) {
                jSONObject.put(entry2.getKey(), entry2.getValue().longValue());
            }
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str2, jSONObject));
        }
        if (abstractC1021420cZt instanceof C1021460cZx) {
            C1021460cZx c1021460cZx = (C1021460cZx) abstractC1021420cZt;
            if (C1021550ca6.LIZ(entity) && z) {
                str = "red_dot_first_component_show_time";
            } else if (C1021550ca6.LIZ(entity) && !z) {
                str = "red_dot_next_component_show_time";
            } else if (C1021550ca6.LIZIZ(entity) && z) {
                str = "bubble_first_component_show_time";
            } else if (C1021550ca6.LIZIZ(entity) && !z) {
                str = "bubble_next_component_show_time";
            } else {
                return MapsKt__MapsKt.emptyMap();
            }
            JSONObject jSONObject2 = new JSONObject();
            if (((C959660ayH) MsgReachFallbackAB.LIZIZ.getValue()).LIZIZ()) {
                jSONObject2.put("timestamp_cold_launch", C1BXN.LIZIZ.LIZIZ());
                jSONObject2.put("timestamp_homepage_first_visible", AbstractC1021420cZt.LIZIZ);
                for (Map.Entry<String, Long> entry3 : c1021460cZx.LIZ.entrySet()) {
                    jSONObject2.put(entry3.getKey(), entry3.getValue().longValue());
                }
            }
            if (z) {
                Long l = c1021460cZx.LIZ.get("timestamp_api_end");
                if (l != null) {
                    long jLongValue = l.longValue();
                    jSONObject2.put("duration_request", jLongValue - c1021460cZx.LIZLLL);
                    jSONObject2.put("duration_data_process", j - jLongValue);
                }
                jSONObject2.put("duration_show", j2 - j);
                jSONObject2.put("duration_total", j2 - c1021460cZx.LIZLLL);
                if (z2) {
                    long jLIZIZ2 = C1BXN.LIZIZ.LIZIZ();
                    jSONObject2.put("timestamp_cold_launch", jLIZIZ2);
                    jSONObject2.put("timestamp_homepage_first_visible", AbstractC1021420cZt.LIZIZ);
                    jSONObject2.put("duration_cold_launch_show", j2 - jLIZIZ2);
                }
                for (Map.Entry<String, Long> entry4 : c1021460cZx.LIZ.entrySet()) {
                    jSONObject2.put(entry4.getKey(), entry4.getValue().longValue());
                }
                for (Map.Entry<String, Long> entry5 : this.LIZIZ.entrySet()) {
                    jSONObject2.put(entry5.getKey(), entry5.getValue().longValue());
                }
            } else {
                jSONObject2.put("duration_show", j2 - j);
                Long l2 = this.LIZIZ.get("timestamp_last_component_dismiss");
                if (l2 != null) {
                    long jLongValue2 = l2.longValue();
                    jSONObject2.put("duration_data_process", j - jLongValue2);
                    jSONObject2.put("duration_total", j2 - jLongValue2);
                }
                jSONObject2.put("timestamp_last_component_dismiss", this.LIZIZ.get("timestamp_last_component_dismiss"));
                jSONObject2.put("timestamp_component_show_start", this.LIZIZ.get("timestamp_component_show_start"));
                jSONObject2.put("timestamp_component_show_end", this.LIZIZ.get("timestamp_component_show_end"));
            }
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str, jSONObject2));
        }
        throw new NoWhenBranchMatchedException();
    }
}
