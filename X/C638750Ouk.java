package X;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Ouk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638750Ouk {

    @SerializedName("enable_async_init")
    public final boolean LJII;

    @SerializedName("enable_async_dispatcher")
    public final boolean LJIIIIZZ;

    @SerializedName("enable")
    public boolean LJIIIZ;

    @SerializedName("service_trigger_source")
    public int LJIIJ;

    @SerializedName("schedule_type")
    public final int LJIILIIL;

    @SerializedName("enable_schedule_by_scene")
    public final boolean LJIILJJIL;

    @SerializedName("performance_smoothing_factor")
    public final float LIZ = 0.5f;

    @SerializedName("performance_trend_window_size")
    public final int LIZIZ = 5;

    @SerializedName("performance_threshold_decrease_factor")
    public final float LIZJ = 0.8f;

    @SerializedName("performance_threshold_increase_factor")
    public final float LIZLLL = 0.01f;

    @SerializedName("performance_degradation_threshold")
    public final float LJ = 0.05f;

    @SerializedName("performance_improvement_threshold")
    public final float LJFF = -0.05f;

    @SerializedName("device_performance_threshold_max_growth_factor")
    public final float LJI = 1.5f;

    @SerializedName("device_performance_thresholds")
    public final Map<String, Double> LJIIJJI = new HashMap();

    @SerializedName("performance_feedback_thresholds")
    public final Map<String, Float> LJIIL = new HashMap();

    @SerializedName("device_performance_count_window")
    public final int LJIILL = 1;

    @SerializedName("unexpected_stop_live_count_thresholds")
    public final Map<String, Integer> LJIILLIIL = new HashMap();

    @SerializedName("ab_params")
    public final Map<String, Boolean> LJIIZILJ = new HashMap();

    @SerializedName("extra_datas_list")
    public final List<String> LJIJ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("anchor_service_init_time")
    public final int LJIJI = 1;

    public final Map<String, Boolean> LIZ() {
        return this.LJIIZILJ;
    }

    public final int LIZIZ() {
        return this.LJIILL;
    }

    public final Map<String, Double> LIZJ() {
        return this.LJIIJJI;
    }

    public final boolean LIZLLL() {
        return this.LJIIIZ;
    }

    public final boolean LJ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        return this.LJIILJJIL;
    }

    public final List<String> LJI() {
        return this.LJIJ;
    }

    public final int LJII() {
        return this.LJIIJ;
    }

    public final Map<String, Integer> LJIIIIZZ() {
        return this.LJIILLIIL;
    }

    public final boolean LJIIIZ() {
        if (this.LJIJI == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ() {
        if (this.LJIJI == 2) {
            return true;
        }
        return false;
    }
}
