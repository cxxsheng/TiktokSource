package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.13Mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20041013Mv {

    @SerializedName("max_quality_diff")
    public float LJIJJ;

    @SerializedName("enable_quality_diff_by_peak")
    public boolean LJIJJLI;

    @SerializedName("max_quality_diff_peak")
    public float LJIL;

    @SerializedName("max_quality_diff_non_peak")
    public float LJJ;

    @SerializedName("fps_threshold")
    public int LJJI;

    @SerializedName("enable_release_texture_render")
    public boolean LJJIIJ;

    @SerializedName("restart_sr_time_threshold")
    public int LJJIIJZLJL;
    public float LIZ = -1.0f;
    public float LIZIZ = -1.0f;

    @SerializedName("quality_type_duration_threshold")
    public Map<Integer, Long> LIZJ = new HashMap();

    @SerializedName("resolution_duration_threshold")
    public Map<Integer, Long> LIZLLL = new HashMap();

    @SerializedName("quality_type_min_duration_threshold")
    public Map<Integer, Long> LJ = new HashMap();

    @SerializedName("resolution_min_duration_threshold")
    public Map<Integer, Long> LJFF = new HashMap();

    @SerializedName("dash_min_duration_threshold")
    public long LJI = 0;

    @SerializedName("dash_sr")
    public boolean LJII = false;

    @SerializedName("splash_ad_sr")
    public boolean LJIIIIZZ = false;

    @SerializedName("splash_ad_sr_max_width")
    public int LJIIIZ = 0;

    @SerializedName("splash_ad_sr_max_height")
    public int LJIIJ = 0;

    @SerializedName("ad_sr")
    public boolean LJIIJJI = false;

    @SerializedName("async_init_sr")
    public int LJIIL = 1;

    @SerializedName("close_sr_for_user_local_videos")
    public boolean LJIILIIL = false;

    @SerializedName("consider_bitrate_v2")
    public boolean LJIILJJIL = false;

    @SerializedName("low_bitrate_sr_ver")
    public int LJIILL = 0;

    @SerializedName("low_bitrate_sr_delay_cnt")
    public int LJIILLIIL = 1;

    @SerializedName("low_bitrate_sr_percent_threshold")
    public float LJIIZILJ = 1.0f;

    @SerializedName("low_bitrate_sr_resolution_filter")
    public List<Integer> LJIJ = new ArrayList();

    @SerializedName("sr_bitrate_curve")
    public Map<Float, C13OK> LJIJI = new HashMap();

    @SerializedName("sr_bitrate_curve_lowest_quality")
    public int LJJIFFI = 0;

    @SerializedName("sr_bitrate_curve_fps_threshold")
    public int LJJII = 0;

    @SerializedName("sr_bitrate_curve_without_1080")
    public boolean LJJIII = false;
}
