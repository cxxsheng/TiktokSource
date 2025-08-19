package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.13K9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13K9 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_quit")
    public final boolean LJFF;

    @SerializedName("enable_adjust_hot_launch_volume")
    public final boolean LJII;

    @SerializedName("background_duration_threshold")
    public final int LJIIJ;

    @SerializedName("open_exp_timestamp")
    public final long LJIIJJI;

    @SerializedName("stable_volume_threshold")
    public final float LJIILLIIL;

    @SerializedName("start_volume_for_mode_1")
    public final float LJIJI;

    @SerializedName("end_volume_for_mode_1")
    public final float LJIJJ;

    @SerializedName("volume_adjust_intervals_speaker")
    public final List<C13KE> LJIJJLI;

    @SerializedName("volume_adjust_intervals_headphone")
    public final List<C13KE> LJIL;

    @SerializedName("time_based_volume_settings")
    public final List<C13KE> LJJ;

    @SerializedName("min_volume")
    public final float LJJII;

    @SerializedName("feature_strategy")
    public final C13KA LJJIIJ;

    @SerializedName("volume_strategy")
    public final Map<String, List<C13KE>> LJJIIJZLJL;

    @SerializedName("boot_adjust_gap_v3")
    public final long LJJIIZ;

    @SerializedName("use_diff")
    public final boolean LJJIIZI;

    @SerializedName("version")
    public final int LIZIZ = 1;

    @SerializedName("consider_head_set")
    public final boolean LIZJ = true;

    @SerializedName("adjust_target_value")
    public final float LIZLLL = 1.0f;

    @SerializedName("adjust_target_threshold")
    public final float LJ = 1.0f;

    @SerializedName("enable_quit_cnt")
    public final int LJI = 2;

    @SerializedName("adjust_target_value_for_hot_launch")
    public final float LJIIIIZZ = 1.0f;

    @SerializedName("adjust_target_threshold_For_hot_launch")
    public final float LJIIIZ = 1.0f;

    @SerializedName("mode")
    public final int LJIIL = 1;

    @SerializedName("strategy_name")
    public final String LJIILIIL = "client.boot_volume_strategy";

    @SerializedName("mean_volume_key")
    public final String LJIILJJIL = "adjust_volume_avg_7_days";

    @SerializedName("std_dev_key")
    public final String LJIILL = "adjust_volume_stddev_7_days";

    @SerializedName("stable_vol_conf")
    public final int LJIIZILJ = 1;

    @SerializedName("stable_threshold")
    public final float LJIJ = 2.0f;

    @SerializedName("max_upward_adjustment")
    public final float LJJI = 1.0f;

    @SerializedName("max_downward_adjustment")
    public final float LJJIFFI = 1.0f;

    @SerializedName("max_volume")
    public final float LJJIII = 1.0f;

    public final float LIZ() {
        return this.LJ;
    }

    public final float LIZIZ() {
        return this.LJIIIZ;
    }

    public final float LIZJ() {
        return this.LIZLLL;
    }

    public final float LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final int LJ() {
        return this.LJIIJ;
    }

    public final long LJFF() {
        return this.LJJIIZ;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public final boolean LJII() {
        return this.LIZ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJII;
    }

    public final boolean LJIIIZ() {
        return this.LJFF;
    }

    public final int LJIIJ() {
        return this.LJI;
    }

    public final float LJIIJJI() {
        return this.LJIJJ;
    }

    public final C13KA LJIIL() {
        return this.LJJIIJ;
    }

    public final float LJIILIIL() {
        return this.LJJIFFI;
    }

    public final float LJIILJJIL() {
        return this.LJJI;
    }

    public final float LJIILL() {
        return this.LJJIII;
    }

    public final String LJIILLIIL() {
        return this.LJIILJJIL;
    }

    public final float LJIIZILJ() {
        return this.LJJII;
    }

    public final int LJIJ() {
        return this.LJIIL;
    }

    public final long LJIJI() {
        return this.LJIIJJI;
    }

    public final float LJIJJ() {
        return this.LJIJ;
    }

    public final int LJIJJLI() {
        return this.LJIIZILJ;
    }

    public final float LJIL() {
        return this.LJIILLIIL;
    }

    public final float LJJ() {
        return this.LJIJI;
    }

    public final String LJJI() {
        return this.LJIILL;
    }

    public final String LJJIFFI() {
        return this.LJIILIIL;
    }

    public final List<C13KE> LJJII() {
        return this.LJJ;
    }

    public final boolean LJJIII() {
        return this.LJJIIZI;
    }

    public final int LJJIIJ() {
        return this.LIZIZ;
    }

    public final List<C13KE> LJJIIJZLJL() {
        return this.LJIL;
    }

    public final List<C13KE> LJJIIZ() {
        return this.LJIJJLI;
    }

    public final Map<String, List<C13KE>> LJJIIZI() {
        return this.LJJIIJZLJL;
    }
}
