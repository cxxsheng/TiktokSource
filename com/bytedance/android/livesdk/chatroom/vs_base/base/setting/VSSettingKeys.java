package com.bytedance.android.livesdk.chatroom.vs_base.base.setting;

import X.C01IK;
import X.C07OM;
import X.C07ON;
import X.C1695840u7f;
import X.C1887507Ks;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.MultiTabConfig;
import com.bytedance.android.livesdk.config.vs.BusinessInformationConfig;
import com.bytedance.android.livesdkapi.model.VSOptimizeConfig;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes34.dex */
public interface VSSettingKeys {
    public static final SettingKey<Boolean> JUDGE_KEYBOARD_QWERTY;
    public static final SettingKey<BusinessInformationConfig> LIVE_BUSINESS_INFORMATION_CONFIG;
    public static final SettingKey<Boolean> LIVE_CAMERA_LAYER_ACTION_USE_POST;
    public static final SettingKey<Boolean> LIVE_ENABLE_ANNIEX_INTERACTIVE_CONTAINER;
    public static final SettingKey<C01IK> LIVE_ENT_BILL_FULLSCREEN_SUPPORT_CONFIG;
    public static final SettingKey<C1695840u7f> LIVE_ENT_BILL_PAGE_PRE_CACHE_CONFIG;
    public static final SettingKey<Boolean> LIVE_FIX_CAMERA_TOOLBAR_RELOAD;
    public static final SettingKey<Boolean> LIVE_INPUT_KEYBOARD_HEIGHT_STATUS_BAR_ADJUST;
    public static final SettingKey<Float> LIVE_KEYBOARD_CHECK_THRESHOLD;
    public static final SettingKey<Boolean> LIVE_KEYBOARD_STATUS_BAR_HEIGHT_ADAPT;
    public static final SettingKey<Boolean> LIVE_MATCHROOM_MULITITAB_FOLDSCREEN_ENABLE;
    public static final SettingKey<C07ON> LIVE_MATCH_MULTITAB_LOWMEMORY;
    public static final SettingKey<Integer> LIVE_MATCH_SEEK_MIN_LIMIT;
    public static final SettingKey<Boolean> LIVE_MOCK_LOW_MEMORY_ON_LOAD_TABS;
    public static final SettingKey<C07OM> LIVE_MULTITAB_LANDSCAPE_EMPTYLIST;
    public static final SettingKey<MultiTabConfig> LIVE_MULTITAB_LOAD_PERFORMANCE;
    public static final SettingKey<C1887507Ks> LIVE_MULTITAB_LOAD_SCATTER;
    public static final SettingKey<Long> LIVE_MULTITAB_LYNX_LOAD_DELAY;
    public static final SettingKey<Boolean> LIVE_MULTITAB_SUBPAGE_HEIGHT_ENABLE;
    public static final SettingKey<Boolean> LIVE_PAID_WEAKEN_ENABLE;
    public static final SettingKey<Boolean> LIVE_ROOM_LINK_LIVE_SUPPORT_UGC;
    public static final SettingKey<Boolean> LIVE_TAB_TEXT_COLOR_BUGFIX;
    public static final SettingKey<Boolean> LIVE_VS_BANNER_HANDLE_SCHEMA;
    public static final SettingKey<Boolean> LIVE_VS_CAMERA_PAUSE_ROOM_TEMP;
    public static final SettingKey<Boolean> LIVE_VS_HANDLE_SCHEMA;
    public static final SettingKey<Float> LIVE_VS_INSIDE_RECORD_PERFORMANCE_LIMIT;
    public static final SettingKey<Boolean> LIVE_VS_INTERACT_MAIN_CAMERA_CHECK_ENABLE;
    public static final SettingKey<Boolean> LIVE_VS_LIVE_ENABLE_PLAY_BACK;
    public static final SettingKey<VSOptimizeConfig> LIVE_VS_OPTIMIZE_CONFIG;
    public static final SettingKey<Long> LIVE_VS_ROOM_PROGRESS_MAX_DURATION;
    public static final SettingKey<Boolean> LIVE_VS_USE_COMPONENT_STRATEGY_IN_PORTRAIT;
    public static final SettingKey<Boolean> LIVE_VS_USE_STREAM_ORIENTATION;
    public static final SettingKey<Boolean> MATCH_ROOM_INTERCEPT_CHAT_TAB;
    public static final SettingKey<Boolean> MATCH_ROOM_PARENT_NOT_INTERCEPT_VERTICAL_EVENT;
    public static final SettingKey<Boolean> MATCH_ROOM_TAB_ENABLE_CLEAR_SCREEN;
    public static final SettingKey<Boolean> MUlTI_TAB_PAID_ROOM_TEMP_WATCH_END_DISABLE_SWIPE;
    public static final SettingKey<Integer> VS_LIVE_INTERACTIVE_CONTAINER_SHOW_TYPE;
    public static final SettingKey<Boolean> enableStyleErrorAdapt;

    static {
        Float fValueOf = Float.valueOf(7.09f);
        LIVE_VS_INSIDE_RECORD_PERFORMANCE_LIMIT = new SettingKey<>("live_vs_inside_record_performance_limit", "直播录屏最低机型打分要求", fValueOf, fValueOf);
        VS_LIVE_INTERACTIVE_CONTAINER_SHOW_TYPE = new SettingKey<>("vs_live_interactive_container_show_type", "节目直播/首播互动组件容器展示形式", 0, 0);
        Boolean bool = Boolean.TRUE;
        enableStyleErrorAdapt = new SettingKey<>("enable_change_vs_episode_extra_style", "是否开启style配置错误纠正适配", bool, bool);
        LIVE_MATCH_SEEK_MIN_LIMIT = new SettingKey<>("live_match_seek_min_limit", "赛事直播时移最小值(秒)", 60, 60);
        LIVE_VS_LIVE_ENABLE_PLAY_BACK = new SettingKey<>("live_vs_support_seek", "节目直播是否支持实时回看进度条；直播首播是否支持高光打点、节目单回看", bool, bool);
        LIVE_VS_ROOM_PROGRESS_MAX_DURATION = new SettingKey<>("live_vs_room_progress_max_duration", "节目进度条最大拖动范围ms", 10800L, 10800L);
        LIVE_FIX_CAMERA_TOOLBAR_RELOAD = new SettingKey<>("live_fix_camera_toolbar_reload", bool, "修复多机位toolbar reload");
        Boolean bool2 = Boolean.FALSE;
        LIVE_VS_USE_COMPONENT_STRATEGY_IN_PORTRAIT = new SettingKey<>("live_vs_use_component_strategy_in_portrait", "直播组件是否接入动态策略(节目)", bool2, bool2, false);
        LIVE_CAMERA_LAYER_ACTION_USE_POST = new SettingKey<>("live_camera_layer_action_use_post", bool, " 多机位layer操作post");
        LIVE_INPUT_KEYBOARD_HEIGHT_STATUS_BAR_ADJUST = new SettingKey<>("ttlive_input_keyboard_height_status_bar_adjust", "直播输入栏高度状态栏调整", bool2, bool2);
        LIVE_MULTITAB_LOAD_PERFORMANCE = new SettingKey<>("live_multitab_load_performance", "多tab性能开关和打分配置", new MultiTabConfig(), new MultiTabConfig());
        LIVE_MATCH_MULTITAB_LOWMEMORY = new SettingKey<>("live_match_multitab_lowmemory", "多tab低内存优化开关", new C07ON(), new C07ON());
        LIVE_MULTITAB_LYNX_LOAD_DELAY = new SettingKey<>("live_multitab_lynx_load_delay", "多tab切换加载delay", 300L, 300L);
        LIVE_MATCHROOM_MULITITAB_FOLDSCREEN_ENABLE = new SettingKey<>("live_matchroom_mulititab_foldscreen_enable", "赛事直播间多tab折叠屏适配开关", bool, bool);
        LIVE_MOCK_LOW_MEMORY_ON_LOAD_TABS = new SettingKey<>("live_mock_low_memory_on_load_tabs", "模拟系统触发低内存回收不可见tabs", bool2, bool2);
        LIVE_TAB_TEXT_COLOR_BUGFIX = new SettingKey<>("live_tab_text_color_bugfix", "解决赛事直播间多tab上文字颜色闪动的兜底开关", bool, bool, true);
        LIVE_MULTITAB_LOAD_SCATTER = new SettingKey<>("live_multitab_load_pre_scatter", "多tab打散加载", new C1887507Ks(), new C1887507Ks());
        MUlTI_TAB_PAID_ROOM_TEMP_WATCH_END_DISABLE_SWIPE = new SettingKey<>("multi_tab_paid_room_temp_watch_end_disable_swipe", bool, "多tab付费直播间试看结束屏蔽多tab切换");
        LIVE_MULTITAB_SUBPAGE_HEIGHT_ENABLE = new SettingKey<>("live_multitab_subpage_height_enable", "赛事直播间流获取失败时贴流高度获取", bool, bool);
        LIVE_MULTITAB_LANDSCAPE_EMPTYLIST = new SettingKey<>("live_multitab_landscape_emptylist", "赛事直播间横屏多tab打开降级", new Object() { // from class: X.07OM

            @SerializedName("enable")
            public boolean LIZ = true;

            @SerializedName("toast")
            public String LIZIZ = "";
        }, new Object() { // from class: X.07OM

            @SerializedName("enable")
            public boolean LIZ = true;

            @SerializedName("toast")
            public String LIZIZ = "";
        });
        MATCH_ROOM_TAB_ENABLE_CLEAR_SCREEN = new SettingKey<>("live_match_room_tab_enable_clear_screen", bool, "竖屏聊天Tab开启清屏手势");
        MATCH_ROOM_INTERCEPT_CHAT_TAB = new SettingKey<>("live_match_room_intercept_chat_tab", bool, "赛事直播间竖屏Tab拦截聊天的横向手势");
        MATCH_ROOM_PARENT_NOT_INTERCEPT_VERTICAL_EVENT = new SettingKey<>("live_match_room_parent_not_intercept_vertical_event", bool, "赛事竖屏tab hybrid item 请求parent不要拦截上下滑");
        LIVE_ROOM_LINK_LIVE_SUPPORT_UGC = new SettingKey<>("live_room_link_live_support_ugc", "ugc直播间是否展示ugc锁链功能", bool, bool, true);
        LIVE_BUSINESS_INFORMATION_CONFIG = new SettingKey<>("live_business_information_config", "是否允许展示商业化信息", new BusinessInformationConfig(), new BusinessInformationConfig());
        Float fValueOf2 = Float.valueOf(80.0f);
        LIVE_KEYBOARD_CHECK_THRESHOLD = new SettingKey<>("live_keyboard_check_threshold", "检测键盘消失的阈值", fValueOf2, fValueOf2);
        JUDGE_KEYBOARD_QWERTY = new SettingKey<>("judge_keyboard_qwerty", "键盘判断显示隐藏时候判断外接键盘", bool, bool);
        LIVE_KEYBOARD_STATUS_BAR_HEIGHT_ADAPT = new SettingKey<>("live_keyboard_status_bar_height_adapt", "键盘检测是否适配状态栏", bool, bool);
        LIVE_VS_USE_STREAM_ORIENTATION = new SettingKey<>("live_vs_use_stream_orientation", "节目横竖版使用stream_orientation", bool2, bool2);
        LIVE_VS_OPTIMIZE_CONFIG = new SettingKey<>("live_vs_optimize_config", "节目直播体验优化", new VSOptimizeConfig(), new VSOptimizeConfig());
        LIVE_ENABLE_ANNIEX_INTERACTIVE_CONTAINER = new SettingKey<>("enable_annieX_interactive_container", "是否启用互动组件使用annieX容器", bool, bool);
        LIVE_VS_BANNER_HANDLE_SCHEMA = new SettingKey<>("live_vs_enable_banner_handle_schema", "活动指示器是否启用节目直播间贴缩流处理", bool, bool);
        LIVE_VS_HANDLE_SCHEMA = new SettingKey<>("live_vs_enable_handle_schema", "活动指示器&&入场信息/官方弹幕是否启用节目直播间贴缩流处理", bool, bool);
        LIVE_VS_INTERACT_MAIN_CAMERA_CHECK_ENABLE = new SettingKey<>("live_vs_interact_main_camera_check_enable", "多机位互动入口按机位检查开关", bool2, bool2);
        LIVE_VS_CAMERA_PAUSE_ROOM_TEMP = new SettingKey<>("live_vs_camera_pause_room_temp", "付费直播间切免费子机位暂停主机位试看状态开关", bool, bool);
        LIVE_PAID_WEAKEN_ENABLE = new SettingKey<>("weaken_paid_label_tag", "付费直播弱化付费标签", bool2, bool);
        LIVE_ENT_BILL_PAGE_PRE_CACHE_CONFIG = new SettingKey<>("live_ent_bill_page_pre_cache_config", "付费直播提单页预加载配置", new C1695840u7f(), new C1695840u7f());
        LIVE_ENT_BILL_FULLSCREEN_SUPPORT_CONFIG = new SettingKey<>("live_ent_bill_fullscreen_support_config", "付费直播提单页全屏配置", new Object() { // from class: X.01IK

            @SerializedName("enable")
            public final boolean LIZ;

            @SerializedName("config")
            public final Map<String, Long> LIZIZ = new LinkedHashMap();
        }, new Object() { // from class: X.01IK

            @SerializedName("enable")
            public final boolean LIZ;

            @SerializedName("config")
            public final Map<String, Long> LIZIZ = new LinkedHashMap();
        });
    }
}
