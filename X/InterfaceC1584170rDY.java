package X;

import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.VSBarrageSetting;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.RecommendShortcutEmoji;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0rDY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1584170rDY {
    public static final PluginProperty<Boolean> LIZ;
    public static final PluginProperty<HashMap<String, String>> LIZIZ;
    public static final PluginProperty<Boolean> LIZJ;
    public static final PluginProperty<BarrageSetting> LIZLLL;
    public static final PluginProperty<VSBarrageSetting> LJ;
    public static final PluginProperty<Boolean> LJFF;
    public static final PluginProperty<Boolean> LJI;
    public static final PluginProperty<Map<String, String>> LJII;
    public static final PluginProperty<RecommendShortcutEmoji> LJIIIIZZ;
    public static final PluginProperty<Integer> LJIIIZ;
    public static final PluginProperty<Integer> LJIIJ;
    public static final PluginProperty<Integer> LJIIJJI;
    public static final PluginProperty<Integer> LJIIL;
    public static final PluginProperty<Boolean> LJIILIIL;
    public static final PluginProperty<Integer> LJIILJJIL;
    public static final PluginProperty<Integer> LJIILL;
    public static final PluginProperty<C1675306aS> LJIILLIIL;
    public static final PluginProperty<Integer> LJIIZILJ;
    public static final PluginProperty<Boolean> LJIJ;
    public static final PluginProperty<Boolean> LJIJI;
    public static final PluginProperty<Integer> LJIJJ;
    public static final PluginProperty<C1728206iz> LJIJJLI;
    public static final PluginProperty<Integer> LJIL;
    public static final PluginProperty<C1602310rgo> LJJ;
    public static final PluginProperty<C1602310rgo> LJJI;
    public static final PluginProperty<Boolean> LJJIFFI;

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new PluginProperty<>("public_screen_load_tip_show", bool);
        LIZIZ = new PluginProperty<>("live_watch_duration_month", new HashMap());
        LIZJ = new PluginProperty<>("live_interactivity_test_log_enable", bool);
        LIZLLL = new PluginProperty<>("live_barrage_setting", new BarrageSetting(false));
        LJ = new PluginProperty<>("vs_barrage_setting", VSBarrageSetting.getDefaultStyleSetting());
        LJFF = new PluginProperty<>("vs_support_realtime_msg_debug", bool);
        LJI = new PluginProperty<>("landscape_block_enable", bool);
        new PluginProperty("danmaku_debug_enable", bool);
        LJII = new PluginProperty<>("live_last_selected_danmaku_tab_memory", new HashMap());
        LJIIIIZZ = new PluginProperty<>("live_input_recommend_shortcut_emoji", new RecommendShortcutEmoji());
        LJIIIZ = new PluginProperty<>("live_keyboard_height_portrait", 0);
        LJIIJ = new PluginProperty<>("live_keyboard_height_landscape", 0);
        LJIIJJI = new PluginProperty<>("live_keyboard_height_portrait_v3", 0);
        LJIIL = new PluginProperty<>("live_keyboard_height_landscape_v3", 0);
        Boolean bool2 = Boolean.TRUE;
        LJIILIIL = new PluginProperty<>("live_screen_tab_send_confirm", bool2);
        LJIILJJIL = new PluginProperty<>("live_input_panel_last_audio", 0);
        LJIILL = new PluginProperty<>("live_input_panel_fusion_emoji_tips_show_times", 0);
        LJIILLIIL = new PluginProperty<>("live_landscape_damaku_setting_reddot", new C1675306aS());
        LJIIZILJ = new PluginProperty<>("audience_enter_room_count", 0);
        LJIJ = new PluginProperty<>("live_video_preview_pin_switch", bool2);
        LJIJI = new PluginProperty<>("live_expression_board_show_from_vip_page", bool);
        LJIJJ = new PluginProperty<>("live_expression_last_select", 0);
        LJIJJLI = new PluginProperty<>("vs_live_landscape_damaku_setting_reddot", new C1728206iz());
        LJIL = new PluginProperty<>("live_subscribe_emoji_tip_time", 0);
        LJJ = new PluginProperty<>("live_simple_danmaku_setting", new C1602310rgo(false, 3, 1.0f, 1.0f, 80.0f));
        LJJI = new PluginProperty<>("live_simple_danmaku_setting", C1602310rgo.class);
        LJJIFFI = new PluginProperty<>("live_user_operate_simple_damaku_setting", bool);
    }
}
