package X;

import android.os.SystemClock;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ycl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868880ycl {
    public final Map<String, Long> LIZ = new LinkedHashMap();
    public final Map<String, String> LIZIZ = new LinkedHashMap();
    public int LIZJ;
    public double LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;

    public final JSONObject LIZIZ() throws JSONException {
        long j;
        long j2;
        JSONObject jSONObject = new JSONObject();
        long jLIZ = LIZ("measure_end_timestamps", "measure_start_timestamps");
        long jLIZ2 = LIZ("layout_end_timestamps", "layout_start_timestamps");
        long jLIZ3 = LIZ("draw_end_timestamps", "draw_start_timestamps");
        long jLIZ4 = LIZ("yoga_layout_start_timestamps", "viewtree_finish_timestamps");
        long j3 = 0;
        if (jLIZ4 < 0) {
            jLIZ4 = 0;
        }
        long jLIZ5 = LIZ("viewtree_finish_timestamps", "start_timestamps");
        if (jLIZ < 0) {
            j = 0;
        } else {
            j = jLIZ;
        }
        long j4 = jLIZ5 + j;
        if (jLIZ2 < 0) {
            j2 = 0;
        } else {
            j2 = jLIZ2;
        }
        long j5 = j4 + j2;
        if (jLIZ3 >= 0) {
            j3 = jLIZ3;
        }
        long j6 = j5 + j3 + jLIZ4;
        long jLIZ6 = LIZ("resource_finish_timestamps", "start_timestamps");
        jSONObject.put("total_duration", j6);
        if (C1873190yji.LIZIZ) {
            jSONObject.put("total_duration_without_resource", j6 - jLIZ6);
        }
        jSONObject.put("resource_duration", jLIZ6);
        jSONObject.put("prototree_duration", LIZ("prototree_finish_timestamps", "resource_finish_timestamps"));
        jSONObject.put("stretchtree_duration", LIZ("stretchtree_finish_timestamps", "prototree_finish_timestamps"));
        jSONObject.put("viewtree_duration", LIZ("viewtree_finish_timestamps", "stretchtree_finish_timestamps"));
        jSONObject.put("measure_duration", jLIZ + jLIZ4);
        jSONObject.put("layout_duration", jLIZ2);
        jSONObject.put("draw_duration", jLIZ3);
        jSONObject.put("tempo_subview_cache_from", this.LJ);
        jSONObject.put("tempo_static_attrs", this.LJI);
        jSONObject.put("tempo_not_static_attrs", this.LJII);
        jSONObject.put("tempo_subview_hit_rate", this.LIZLLL);
        jSONObject.put("tempo_full_preload_hit", this.LJFF);
        jSONObject.put("reuseLevel", this.LIZJ);
        jSONObject.put("engine_counters", EvilEngine.LJIIIZ.get());
        for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public final void LIZJ(int i) {
        this.LIZJ = i | this.LIZJ;
    }

    public static void LJ(C1868880ycl c1868880ycl, String event) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c1868880ycl.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        c1868880ycl.LIZ.put(event, Long.valueOf(jElapsedRealtime));
    }

    public final void LIZLLL(String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (str != null && str.length() > 0) {
            this.LIZIZ.put(event, str);
        }
    }

    public final long LIZ(String str, String str2) {
        long jLongValue;
        if (this.LIZ.containsKey(str) && this.LIZ.containsKey(str2)) {
            Long l = (Long) ((LinkedHashMap) this.LIZ).get(str);
            long jLongValue2 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            Long l2 = (Long) ((LinkedHashMap) this.LIZ).get(str2);
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            }
            return jLongValue - jLongValue2;
        }
        return -1L;
    }
}
