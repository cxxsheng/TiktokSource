package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0rul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610960rul {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_fluency")
    public boolean LIZIZ;

    @SerializedName("radical_degrade")
    public boolean LIZJ;

    @SerializedName("local_perf_test_enable")
    public boolean LJ;

    @SerializedName("push_interval_debug")
    public boolean LJFF;

    @SerializedName("upgrade_scene")
    public Map<String, Integer> LJIIIIZZ;

    @SerializedName("upgrade_notes_schema")
    public String LJIIJJI;

    @SerializedName("advanced_Degrade")
    public boolean LJIJ;

    @SerializedName("stable_days")
    public long LIZLLL = 3;

    @SerializedName("degrade_scene")
    public Map<String, Integer> LJI = MapsKt__MapsKt.mapOf(TuplesKt.to("toolbar_anim", 1), TuplesKt.to("short_touch_anim", 1), TuplesKt.to("high_level_enter_anim", 2), TuplesKt.to("high_level_ecom_anim", 0), TuplesKt.to("hot_comment_tray", 0), TuplesKt.to("portrait_danmaku", 0), TuplesKt.to("like_flow", 0), TuplesKt.to("comment_carnival", 0), TuplesKt.to("public_screen_anim", 1), TuplesKt.to("hour_rank_anim", 0), TuplesKt.to("live_drawer_anim", 0), TuplesKt.to("hide_other_digg", 0), TuplesKt.to("gift_tray_anim", 0), TuplesKt.to("interactive_comp_delay", 0), TuplesKt.to("disable_high_level_enter", 1), TuplesKt.to("disable_gift_tray", 1), TuplesKt.to("disable_global_notify", 1), TuplesKt.to("disable_gift_effect", 1), TuplesKt.to("disable_hour_rank", 1), TuplesKt.to("disable_long_touch", 1), TuplesKt.to("disable_top_right_banner", 1));

    @SerializedName("degrade_scene_description")
    public Map<String, String> LJII = MapsKt__MapsKt.mapOf(TuplesKt.to("toolbar_anim", "Toolbar动画"), TuplesKt.to("short_touch_anim", "短触动画"), TuplesKt.to("high_level_enter_anim", "高级进房消息"), TuplesKt.to("high_level_ecom_anim", "高级购买消息"), TuplesKt.to("hot_comment_tray", "热评托盘"), TuplesKt.to("portrait_danmaku", "竖屏场景下弹幕"), TuplesKt.to("like_flow", "飘赞"), TuplesKt.to("comment_carnival", "评论狂欢"), TuplesKt.to("public_screen_anim", "公屏动画"), TuplesKt.to("hour_rank_anim", "小时榜动画"), TuplesKt.to("live_drawer_anim", "更多直播动画"), TuplesKt.to("gift_tray_anim", "礼物托盘动画"), TuplesKt.to("high_level_enter_anim", "高级进场动画"), TuplesKt.to("interactive_comp_delay", "交互层延迟组件"), TuplesKt.to("disable_high_level_enter", "屏蔽高级进场"), TuplesKt.to("disable_gift_tray", " 屏蔽礼物托盘"), TuplesKt.to("disable_global_notify", "屏蔽全服广播"), TuplesKt.to("disable_gift_effect", "屏蔽大礼物效果"), TuplesKt.to("disable_hour_rank", "屏蔽小时榜"), TuplesKt.to("disable_long_touch", "屏蔽长触"), TuplesKt.to("disable_top_right_banner", "屏蔽活动banner"));

    @SerializedName("upgrade_scene_description")
    public Map<String, String> LJIIIZ = MapsKt__MapsKt.emptyMap();

    @SerializedName("degrade_notes_schema")
    public String LJIIJ = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fcommunity_openlive_douyin%2Fpages%2Fscreen_cast_rule%2Ftemplate.js&enable_latch=1%0A&hide_nav_bar=1";

    @SerializedName("push_times_limit")
    public int LJIIL = 5;

    @SerializedName("push_time_gap")
    public long LJIILIIL = 60;

    @SerializedName("push_show_duration")
    public long LJIILJJIL = 5;

    @SerializedName("push_delay_duration")
    public long LJIILL = 10;

    @SerializedName("level_inheritance_time_limit")
    public long LJIILLIIL = 60;

    @SerializedName("push_device_level")
    public List<Integer> LJIIZILJ = CollectionsKt__CollectionsJVMKt.listOf(1);

    public final String LIZ() {
        return this.LJIIJ;
    }

    public final Map<String, Integer> LIZIZ() {
        return this.LJI;
    }

    public final Map<String, String> LIZJ() {
        return this.LJII;
    }

    public final long LIZLLL() {
        return this.LJIILLIIL;
    }

    public final long LJ() {
        return this.LJIILL;
    }

    public final List<Integer> LJFF() {
        return this.LJIIZILJ;
    }

    public final long LJI() {
        return this.LJIILJJIL;
    }

    public final boolean LJII() {
        return this.LIZJ;
    }

    public final long LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final boolean LJIIIZ() {
        return this.LIZIZ;
    }

    public final boolean LJIIJ() {
        return this.LIZ;
    }
}
