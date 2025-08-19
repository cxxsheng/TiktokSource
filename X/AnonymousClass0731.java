package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageFilterKeywordSetting;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSetting;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0731, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0731 {
    public static final PluginProperty<VideoResolutionItem> LIZ = new PluginProperty<>("live_replay_last_selected_resolution", new VideoResolutionItem(null, null));
    public static final PluginProperty<VideoResolutionItem> LIZIZ = new PluginProperty<>("live_replay_selected_resolution", new VideoResolutionItem(null, null));
    public static final PluginProperty<Boolean> LIZJ;
    public static final PluginProperty<Boolean> LIZLLL;
    public static final PluginProperty<Boolean> LJ;
    public static final PluginProperty<Boolean> LJFF;
    public static final PluginProperty<Boolean> LJI;
    public static final PluginProperty<Boolean> LJII;
    public static final PluginProperty<ReplayBarrageSetting> LJIIIIZZ;
    public static final PluginProperty<ReplayBarrageSetting> LJIIIZ;
    public static final PluginProperty<Boolean> LJIIJ;
    public static final PluginProperty<Boolean> LJIIJJI;
    public static final PluginProperty<Boolean> LJIIL;
    public static final PluginProperty<Boolean> LJIILIIL;
    public static final PluginProperty<Boolean> LJIILJJIL;
    public static final PluginProperty<Boolean> LJIILL;
    public static final PluginProperty<Boolean> LJIILLIIL;
    public static final PluginProperty<Map<String, Number>> LJIIZILJ;
    public static final PluginProperty<Integer> LJIJ;
    public static final PluginProperty<Long> LJIJI;
    public static final PluginProperty<Integer> LJIJJ;
    public static final PluginProperty<Integer> LJIJJLI;
    public static final PluginProperty<HashSet<Object>> LJIL;
    public static final PluginProperty<HashMap<String, String>> LJJ;
    public static final PluginProperty<HashMap<String, String>> LJJI;

    static {
        Boolean bool = Boolean.FALSE;
        LIZJ = new PluginProperty<>("replay_float_window_guide_show", bool);
        LIZLLL = new PluginProperty<>("replay_float_window_used", bool);
        LJ = new PluginProperty<>("replay_float_window_open_notified", bool);
        LJFF = new PluginProperty<>("replay_cache_cancel_task_has_confirmed", bool);
        LJI = new PluginProperty<>("replay_float_window_open", bool);
        LJII = new PluginProperty<>("replay_landscape_block_enable", bool);
        LJIIIIZZ = new PluginProperty<>("replay_barrage_setting", ReplayBarrageSetting.getDefaultStyleSetting());
        LJIIIZ = new PluginProperty<>("replay_barrage_portrait_setting", ReplayBarrageSetting.getDefaultPortraitStyleSetting());
        Boolean bool2 = Boolean.TRUE;
        LJIIJ = new PluginProperty<>("replay_over_write_barrage_setting", bool2);
        new PluginProperty("replay_play_barrage_filter_keyword", new ReplayBarrageFilterKeywordSetting());
        LJIIJJI = new PluginProperty<>("replay_danmaku_debug_enable", bool);
        new PluginProperty("replay_danmu_setting_function_reddot_type", new LinkedHashMap());
        new PluginProperty("replay_color_danmu_filter_reddot_clicked", bool);
        LJIIL = new PluginProperty<>("replay_first_open_hdr", bool2);
        LJIILIIL = new PluginProperty<>("replay_player_view_lock_pop_can_show", bool2);
        LJIILJJIL = new PluginProperty<>("replay_toolbar_more_has_clicked_red_dot_portrait", bool);
        LJIILL = new PluginProperty<>("replay_toolbar_more_has_clicked_red_dot_landscape", bool);
        LJIILLIIL = new PluginProperty<>("replay_support_realtime_msg_debug", bool);
        LJIIZILJ = new PluginProperty<>("replay_privilege_clarity_frequency", new LinkedHashMap());
        new PluginProperty("vs_interactive_debug_enable", bool);
        LJIJ = new PluginProperty<>("vs_bubble_show_count", 0);
        LJIJI = new PluginProperty<>("vs_bubble_show_last_time", 0L);
        LJIJJ = new PluginProperty<>("live_keyboard_height_portrait_v3", 0);
        LJIJJLI = new PluginProperty<>("live_keyboard_height_landscape_v3", 0);
        LJIL = new PluginProperty<>("live_vs_board_dress_reddot_clicked", new HashSet());
        LJJ = new PluginProperty<>("live_vs_board_last_select_skin", new HashMap());
        LJJI = new PluginProperty<>("live_vs_board_last_select_badge", new HashMap());
    }
}
