package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1Hk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370461Hk1 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("down_limit_score")
    public float LIZJ;

    @SerializedName("force_enable")
    public boolean LIZLLL;

    @SerializedName("enable_local_debug")
    public boolean LJ;

    @SerializedName("enable_local_performance_debug")
    public boolean LJFF;

    @SerializedName("enable_local_performance_level")
    public int LJI;

    @SerializedName("enable_device_degrade_common")
    public boolean LJII;

    @SerializedName("up_limit_score")
    public float LIZIZ = 7.15f;

    @SerializedName("widget_hide_list_common")
    public List<String> LJIIIIZZ = new ArrayList();

    @SerializedName("animation_hide_list_common")
    public List<String> LJIIIZ = new ArrayList(Arrays.asList("animation_rank", "animation_gift_tray", "animation_merge_message", "animation_gift_panel"));

    @SerializedName("interaction_delay_time_limit_common")
    public long LJIIJ = 1000;

    @SerializedName("interaction_delay_time_limit_badly")
    public long LJIIJJI = PageSessionHandleDelay.DEFAULT;

    @SerializedName("enable_device_degrade_badly")
    public boolean LJIIL = false;

    @SerializedName("widget_hide_list_badly")
    public List<String> LJIILIIL = new ArrayList(Arrays.asList("widget_rank", "widget_vertical_rank", "widget_gift_tray", "widget_big_gift", "widget_merge_message"));

    @SerializedName("enable_revenue_opt")
    public boolean LJIILJJIL = true;

    @SerializedName("enable_community_opt")
    public boolean LJIILL = true;

    @SerializedName("enable_perf_message")
    public boolean LJIILLIIL = false;

    @SerializedName("enable_alogger_degrade")
    public boolean LJIIZILJ = false;

    @SerializedName("enable_interaction_monitor_degrade")
    public boolean LJIJ = false;

    @SerializedName("enable_move_sampling_degrade")
    public boolean LJIJI = false;

    @SerializedName("enable_recover_by_performance")
    public boolean LJIJJ = true;
}
