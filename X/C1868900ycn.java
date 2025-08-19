package X;

import com.bytedance.locallife.tempo2.engine.TempoEngine;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ycn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868900ycn {
    public final Map<String, Long> LIZ = new LinkedHashMap();
    public final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();
    public int LIZJ;
    public double LIZLLL;
    public int LJ;
    public int LJFF;
    public volatile int LJI;
    public volatile int LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;

    public final JSONObject LIZJ() throws JSONException {
        long j;
        long j2;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        long jLongValue8;
        long jLongValue9;
        long jLongValue10;
        long jLongValue11;
        long jLongValue12;
        long jLongValue13;
        long jLongValue14;
        long jLongValue15;
        long jLongValue16;
        long jLongValue17;
        long jLongValue18;
        long jLongValue19;
        long jLongValue20;
        long jLongValue21;
        long jLongValue22;
        long jLongValue23;
        long jLongValue24;
        if (this.LJIIIIZZ) {
            JSONObject jSONObject = new JSONObject();
            long jLIZ = LIZ("viewtree_finish_timestamps", "start_timestamps");
            long jLIZ2 = LIZ("resource_finish_timestamps", "start_timestamps");
            jSONObject.put("total_duration", jLIZ);
            if (C1869770yeC.LIZIZ) {
                jSONObject.put("total_duration_without_resource", jLIZ - jLIZ2);
            }
            jSONObject.put("resource_duration", jLIZ2);
            jSONObject.put("prototree_duration", LIZ("prototree_finish_timestamps", "resource_finish_timestamps"));
            jSONObject.put("stretchtree_duration", LIZ("stretchtree_finish_timestamps", "prototree_finish_timestamps"));
            jSONObject.put("viewtree_duration", LIZ("viewtree_finish_timestamps", "stretchtree_finish_timestamps"));
            jSONObject.put("wait_load_duration", LIZ("start_timestamps", "trigger_timestamps"));
            Long l = (Long) ((LinkedHashMap) this.LIZ).get("start_timestamps");
            if (l != null) {
                jLongValue19 = l.longValue();
            } else {
                jLongValue19 = -1;
            }
            jSONObject.put("start_timestamps", jLongValue19);
            Long l2 = (Long) ((LinkedHashMap) this.LIZ).get("trigger_timestamps");
            if (l2 != null) {
                jLongValue20 = l2.longValue();
            } else {
                jLongValue20 = -1;
            }
            jSONObject.put("trigger_timestamps", jLongValue20);
            Long l3 = (Long) ((LinkedHashMap) this.LIZ).get("resource_finish_timestamps");
            if (l3 != null) {
                jLongValue21 = l3.longValue();
            } else {
                jLongValue21 = -1;
            }
            jSONObject.put("resource_finish_timestamps", jLongValue21);
            Long l4 = (Long) ((LinkedHashMap) this.LIZ).get("prototree_finish_timestamps");
            if (l4 != null) {
                jLongValue22 = l4.longValue();
            } else {
                jLongValue22 = -1;
            }
            jSONObject.put("prototree_finish_timestamps", jLongValue22);
            Long l5 = (Long) ((LinkedHashMap) this.LIZ).get("stretchtree_finish_timestamps");
            if (l5 != null) {
                jLongValue23 = l5.longValue();
            } else {
                jLongValue23 = -1;
            }
            jSONObject.put("stretchtree_finish_timestamps", jLongValue23);
            Long l6 = (Long) ((LinkedHashMap) this.LIZ).get("viewtree_finish_timestamps");
            if (l6 != null) {
                jLongValue24 = l6.longValue();
            } else {
                jLongValue24 = -1;
            }
            jSONObject.put("viewtree_finish_timestamps", jLongValue24);
            jSONObject.put("tempo_subview_cache_from", this.LJ);
            jSONObject.put("tempo_static_attrs", this.LJIIJ);
            jSONObject.put("tempo_not_static_attrs", this.LJIIJJI);
            jSONObject.put("tempo_subview_hit_rate", LIZIZ(this.LIZLLL));
            jSONObject.put("reuseLevel", this.LIZJ);
            jSONObject.put("engine_counters", TempoEngine.LJIIZILJ.get());
            for (Map.Entry<String, String> entry : this.LIZIZ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        long jLIZ3 = LIZ("measure_end_timestamps", "measure_start_timestamps");
        long jLIZ4 = LIZ("layout_end_timestamps", "layout_start_timestamps");
        long jLIZ5 = LIZ("draw_end_timestamps", "draw_start_timestamps");
        long jLIZ6 = LIZ("yoga_layout_start_timestamps", "viewtree_finish_timestamps");
        long j3 = 0;
        if (jLIZ6 < 0) {
            jLIZ6 = 0;
        }
        long jLIZ7 = LIZ("viewtree_finish_timestamps", "start_timestamps");
        if (jLIZ3 < 0) {
            j = 0;
        } else {
            j = jLIZ3;
        }
        long j4 = jLIZ7 + j;
        if (jLIZ4 < 0) {
            j2 = 0;
        } else {
            j2 = jLIZ4;
        }
        long j5 = j4 + j2;
        if (jLIZ5 >= 0) {
            j3 = jLIZ5;
        }
        long j6 = j5 + j3 + jLIZ6;
        long jLIZ8 = LIZ("resource_finish_timestamps", "start_timestamps");
        jSONObject2.put("total_duration", j6);
        jSONObject2.put("total_load_duration", LIZ("draw_end_timestamps", "start_timestamps"));
        if (C1869770yeC.LIZIZ) {
            jSONObject2.put("total_duration_without_resource", j6 - jLIZ8);
        }
        long jLIZ9 = LIZ("viewtree_finish_timestamps", "stretchtree_finish_timestamps");
        jSONObject2.put("resource_duration", jLIZ8);
        jSONObject2.put("consume_preload_duration", LIZ("consume_preload_finish_timestamps", "resource_finish_timestamps"));
        jSONObject2.put("prototree_duration", LIZ("prototree_finish_timestamps", "consume_preload_finish_timestamps"));
        jSONObject2.put("stretchtree_duration", LIZ("stretchtree_finish_timestamps", "prototree_finish_timestamps"));
        jSONObject2.put("viewtree_duration", jLIZ9);
        jSONObject2.put("worker_thread_duration", LIZ("worker_thread_finish_timestamps", "start_timestamps"));
        jSONObject2.put("switch_main_duration", LIZ("main_thread_start_timestamps", "worker_thread_finish_timestamps"));
        jSONObject2.put("main_thread_occupy_duration", LIZ("draw_end_timestamps", "main_thread_start_timestamps"));
        jSONObject2.put("yoga_cal_duration", jLIZ6);
        jSONObject2.put("measure_duration", jLIZ3 + jLIZ6);
        jSONObject2.put("layout_duration", jLIZ4);
        jSONObject2.put("draw_duration", jLIZ5);
        jSONObject2.put("wait_load_duration", LIZ("start_timestamps", "trigger_timestamps"));
        jSONObject2.put("view_render_duration", LIZ("draw_end_timestamps", "viewtree_finish_timestamps"));
        jSONObject2.put("add_view_duration", LIZ("addview_finish_timestamps", "addview_start_timestamps"));
        Long l7 = (Long) ((LinkedHashMap) this.LIZ).get("start_timestamps");
        if (l7 != null) {
            jLongValue = l7.longValue();
        } else {
            jLongValue = -1;
        }
        jSONObject2.put("start_timestamps", jLongValue);
        Long l8 = (Long) ((LinkedHashMap) this.LIZ).get("trigger_timestamps");
        if (l8 != null) {
            jLongValue2 = l8.longValue();
        } else {
            jLongValue2 = -1;
        }
        jSONObject2.put("trigger_timestamps", jLongValue2);
        Long l9 = (Long) ((LinkedHashMap) this.LIZ).get("resource_finish_timestamps");
        if (l9 != null) {
            jLongValue3 = l9.longValue();
        } else {
            jLongValue3 = -1;
        }
        jSONObject2.put("resource_finish_timestamps", jLongValue3);
        Long l10 = (Long) ((LinkedHashMap) this.LIZ).get("prototree_finish_timestamps");
        if (l10 != null) {
            jLongValue4 = l10.longValue();
        } else {
            jLongValue4 = -1;
        }
        jSONObject2.put("prototree_finish_timestamps", jLongValue4);
        Long l11 = (Long) ((LinkedHashMap) this.LIZ).get("stretchtree_finish_timestamps");
        if (l11 != null) {
            jLongValue5 = l11.longValue();
        } else {
            jLongValue5 = -1;
        }
        jSONObject2.put("stretchtree_finish_timestamps", jLongValue5);
        Long l12 = (Long) ((LinkedHashMap) this.LIZ).get("yoga_layout_start_timestamps");
        if (l12 != null) {
            jLongValue6 = l12.longValue();
        } else {
            jLongValue6 = -1;
        }
        jSONObject2.put("yoga_layout_start_timestamps", jLongValue6);
        Long l13 = (Long) ((LinkedHashMap) this.LIZ).get("measure_start_timestamps");
        if (l13 != null) {
            jLongValue7 = l13.longValue();
        } else {
            jLongValue7 = -1;
        }
        jSONObject2.put("measure_start_timestamps", jLongValue7);
        Long l14 = (Long) ((LinkedHashMap) this.LIZ).get("measure_end_timestamps");
        if (l14 != null) {
            jLongValue8 = l14.longValue();
        } else {
            jLongValue8 = -1;
        }
        jSONObject2.put("measure_end_timestamps", jLongValue8);
        Long l15 = (Long) ((LinkedHashMap) this.LIZ).get("layout_start_timestamps");
        if (l15 != null) {
            jLongValue9 = l15.longValue();
        } else {
            jLongValue9 = -1;
        }
        jSONObject2.put("layout_start_timestamps", jLongValue9);
        Long l16 = (Long) ((LinkedHashMap) this.LIZ).get("layout_end_timestamps");
        if (l16 != null) {
            jLongValue10 = l16.longValue();
        } else {
            jLongValue10 = -1;
        }
        jSONObject2.put("layout_end_timestamps", jLongValue10);
        Long l17 = (Long) ((LinkedHashMap) this.LIZ).get("viewtree_finish_timestamps");
        if (l17 != null) {
            jLongValue11 = l17.longValue();
        } else {
            jLongValue11 = -1;
        }
        jSONObject2.put("viewtree_finish_timestamps", jLongValue11);
        Long l18 = (Long) ((LinkedHashMap) this.LIZ).get("main_thread_start_timestamps");
        if (l18 != null) {
            jLongValue12 = l18.longValue();
        } else {
            jLongValue12 = -1;
        }
        jSONObject2.put("main_thread_start_timestamps", jLongValue12);
        Long l19 = (Long) ((LinkedHashMap) this.LIZ).get("addview_start_timestamps");
        if (l19 != null) {
            jLongValue13 = l19.longValue();
        } else {
            jLongValue13 = -1;
        }
        jSONObject2.put("addview_start_timestamps", jLongValue13);
        Long l20 = (Long) ((LinkedHashMap) this.LIZ).get("addview_finish_timestamps");
        if (l20 != null) {
            jLongValue14 = l20.longValue();
        } else {
            jLongValue14 = -1;
        }
        jSONObject2.put("addview_finish_timestamps", jLongValue14);
        Long l21 = (Long) ((LinkedHashMap) this.LIZ).get("draw_start_timestamps");
        if (l21 != null) {
            jLongValue15 = l21.longValue();
        } else {
            jLongValue15 = -1;
        }
        jSONObject2.put("draw_start_timestamps", jLongValue15);
        Long l22 = (Long) ((LinkedHashMap) this.LIZ).get("draw_end_timestamps");
        if (l22 != null) {
            jLongValue16 = l22.longValue();
        } else {
            jLongValue16 = -1;
        }
        jSONObject2.put("draw_end_timestamps", jLongValue16);
        Long l23 = (Long) ((LinkedHashMap) this.LIZ).get("finish_timestamps");
        if (l23 != null) {
            jLongValue17 = l23.longValue();
        } else {
            jLongValue17 = -1;
        }
        jSONObject2.put("finish_timestamps", jLongValue17);
        Long l24 = (Long) ((LinkedHashMap) this.LIZ).get("worker_thread_finish_timestamps");
        if (l24 != null) {
            jLongValue18 = l24.longValue();
        } else {
            jLongValue18 = -1;
        }
        jSONObject2.put("worker_thread_finish_timestamps", jLongValue18);
        jSONObject2.put("tempo_subview_cache_from", this.LJ);
        jSONObject2.put("tempo_static_attrs", this.LJIIJ);
        jSONObject2.put("tempo_layout_in_worker_thread", this.LJI);
        jSONObject2.put("tempo_not_static_attrs", this.LJIIJJI);
        jSONObject2.put("tempo_pre_measure_hit", this.LJII);
        jSONObject2.put("tempo_subview_hit_rate", LIZIZ(this.LIZLLL));
        jSONObject2.put("tempo_full_preload_hit", this.LJFF);
        jSONObject2.put("reuseLevel", this.LIZJ);
        jSONObject2.put("stretch_long_wait", this.LJIIIZ);
        jSONObject2.put("engine_counters", TempoEngine.LJIIZILJ.get());
        for (Map.Entry<String, String> entry2 : this.LIZIZ.entrySet()) {
            jSONObject2.put(entry2.getKey(), entry2.getValue());
        }
        return jSONObject2;
    }

    public final void LIZLLL(int i) {
        this.LIZJ = i | this.LIZJ;
    }

    public static String LIZIZ(double d) {
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d * 100)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void LJ(long j, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.put(event, Long.valueOf(j));
    }

    public final void LJFF(String event, String str) {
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
