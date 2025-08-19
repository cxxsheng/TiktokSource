package com.bytedance.android.live.commonui;

import X.C077X;
import X.C07OG;
import X.C0C67;
import X.C1948207dN;
import X.C1EXZ;
import X.C1EY1;
import X.C666240Pxz;
import X.C908550Zdq;
import X.C918090ZtE;
import X.C918140ZtJ;
import X.C918980Zuf;
import X.C937350aOI;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.config.LiveFeatureConfig;
import com.bytedance.android.live.feature.config.LiveFeatureEventFilterConfig;
import com.bytedance.android.live.feature.config.LivePostClientSequenceConfig;
import com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig;
import com.bytedance.android.livesdk.config.ai.LiveHARConfig;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.bytedance.android.livesdkapi.model.CommunityFoldFixConfig;
import com.bytedance.android.livesdkapi.model.LiveUnifyBoxConfig;
import com.bytedance.android.livesdkapi.model.VSFoldFixConfig;

/* loaded from: classes16.dex */
public interface LiveSettingKeys {
    public static final SettingKey<Boolean> ENABLE_IMAGE_DEFAULT_565;
    public static final SettingKey<Boolean> LIVE_ADD_BASE_RESOLUTION_FPS_FEATURE;
    public static final SettingKey<LiveAiAsrConfig> LIVE_AI_ASR_CONFIG;
    public static final SettingKey<LiveHARConfig> LIVE_AI_HAR;
    public static final SettingKey<C908550Zdq> LIVE_AI_PREVIEW_WORMHOLE_CONFIG;
    public static final SettingKey<C1948207dN> LIVE_AUDIENCE_RESOLUTION_UI;
    public static final SettingKey<Boolean> LIVE_BLOCK_CODE_OPT;
    public static final SettingKey<CommunityFoldFixConfig> LIVE_COMMUNITY_FOLD_FIX_CONFIG;
    public static final SettingKey<Long> LIVE_COOPERATION_PARTNER_CARD_ANIMATION_DELAYED_REPORT_TIME;
    public static final SettingKey<Boolean> LIVE_DOUYIN_STATUS_BAR_CONFIG;
    public static final SettingKey<C1EXZ> LIVE_DRAW_SCROLL_CONFIG;
    public static final SettingKey<Boolean> LIVE_ENABLE_LOADING_NEW_ANIMATION;
    public static final SettingKey<Boolean> LIVE_ENABLE_OPT_LOADING_ANIMATION;
    public static final SettingKey<LiveFeatureConfig> LIVE_FEATURE_CONFIG;
    public static final SettingKey<LiveFeatureEventFilterConfig> LIVE_FEATURE_EVENT_FILTER_CONFIG;
    public static final SettingKey<Boolean> LIVE_FOLLOW_COVER_PRE_PULLSTREAM;
    public static final SettingKey<C918090ZtE> LIVE_FRESCO_CONFIG_KEY;
    public static final SettingKey<Integer> LIVE_GIFT_MULTIPLE_SEND_OPTIMIZE;
    public static final SettingKey<Boolean> LIVE_GIFT_MULTIPLE_SEND_OPTIMIZE_BLOCK_INTERACT;
    public static final SettingKey<Integer> LIVE_LANDSCAPE_ENTRANCE_STYLE;
    public static final SettingKey<Boolean> LIVE_LANDSCAPE_NEW_STYLE;
    public static final SettingKey<Boolean> LIVE_LANDSCAPE_NEW_STYLE_IN_MEDIA;
    public static final SettingKey<Double> LIVE_LANDSCAPE_SCROLL_ANGLE;
    public static final SettingKey<Integer> LIVE_LANDSCAPE_SUPPORT_SLIDE_UP_DOWN;
    public static final SettingKey<Boolean> LIVE_MULTI_CAMERA_SERVICES;
    public static final SettingKey<Boolean> LIVE_MULTI_FAN_TICKET_OPTIMIZE;
    public static final SettingKey<Boolean> LIVE_NEW_PANEL_SWITCH;
    public static final SettingKey<C666240Pxz> LIVE_PLAYER_SMOOTH_ENTER_ROOM = new SettingKey<>("live_player_smooth_enter_room", "多人场景预览流播放器平滑进房优化", new C666240Pxz(), new C666240Pxz());
    public static final SettingKey<LivePostClientSequenceConfig> LIVE_POST_CLIENT_SEQUENCE_CONFIG;
    public static final SettingKey<C077X> LIVE_REN_QI_BAO;
    public static final SettingKey<C918140ZtJ> LIVE_ROOM_MICSEAT_UNIFIED_ICON;
    public static final SettingKey<Double> LIVE_SCOLLABLE_ANGLE;
    public static final SettingKey<C918980Zuf> LIVE_SCROLL_SWITCH_CONFIG;
    public static final SettingKey<Integer> LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG;
    public static final SettingKey<Boolean> LIVE_SLIDE_BLOCK_SWITCH;
    public static final SettingKey<Integer> LIVE_STRATEGY_FAST_SCROLL_RECG_ROOM_COUNT;
    public static final SettingKey<Boolean> LIVE_STRATEGY_PLATFROM_SETTING_ENABLE;
    public static final SettingKey<Integer> LIVE_STREAM_DATA_MOCK;
    public static final SettingKey<C0C67> LIVE_TALK_ROOM_LOTTIE_ANIM_OPTIMIZE;
    public static final SettingKey<Boolean> LIVE_TOOL_BAR_LOAD_OPT;
    public static final SettingKey<LiveUnifyBoxConfig> LIVE_UNIFY_BOX_CONFIG;
    public static final SettingKey<C937350aOI> LIVE_VBOOST_OPT;
    public static final SettingKey<VSFoldFixConfig> LIVE_VS_FOLD_FIX_CONFIG;
    public static final SettingKey<C1EY1> MOVE_SAMPLING_CONFIG;
    public static final SettingKey<Integer> RED_DOT_SHOW_COUNT_MANAGE;
    public static final SettingKey<String> STRATEGY_INFO_DATA;
    public static final SettingKey<Boolean> UNABLE_NAME_EQUALS;
    public static final SettingKey<C07OG> VS_PRIVILEGE;

    static {
        Boolean bool = Boolean.TRUE;
        ENABLE_IMAGE_DEFAULT_565 = new SettingKey<>("enable_image_default_565", bool, "是否默认开启565");
        LIVE_FRESCO_CONFIG_KEY = new SettingKey<>("live_fresco_config_key", "fresco图片库缓存key优化", new C918090ZtE(), new C918090ZtE());
        RED_DOT_SHOW_COUNT_MANAGE = new SettingKey<>("live_red_dot_show_count", 3, "黄点规范，展示n次数后消失，0代表仅展示不会消失");
        Double dValueOf = Double.valueOf(-1.0d);
        LIVE_SCOLLABLE_ANGLE = new SettingKey<>("live_scrollable_angle", "直播内流滑动角度调整", dValueOf, dValueOf);
        MOVE_SAMPLING_CONFIG = new SettingKey<>("move_sampling_config", "滑动事件采样的配置", new C1EY1(), new C1EY1());
        Boolean bool2 = Boolean.FALSE;
        LIVE_SLIDE_BLOCK_SWITCH = new SettingKey<>("live_slide_block_switch", "修复直播间卡顿的问题", bool2, bool2);
        LIVE_LANDSCAPE_SUPPORT_SLIDE_UP_DOWN = new SettingKey<>("live_landscape_support_slide_up_down", "直播横屏支持上下滑", 0, 0);
        LIVE_DRAW_SCROLL_CONFIG = new SettingKey<>("live_draw_scroll_config", new C1EXZ(), "内流滑动参数调优");
        LIVE_LANDSCAPE_NEW_STYLE = new SettingKey<>("landscape_standard_switch", "横屏新版布局样式", bool, bool, true);
        LIVE_LANDSCAPE_ENTRANCE_STYLE = new SettingKey<>("live_landscape_entrance_style", "直播间切换横屏入口样式", 0, 0);
        LIVE_LANDSCAPE_NEW_STYLE_IN_MEDIA = new SettingKey<>("live_landscape_standard_switch_in_media", "是否在媒体直播间启用横屏标准化", bool, bool);
        LIVE_BLOCK_CODE_OPT = new SettingKey<>("live_block_code_opt", "比较零散的耗时逻辑优化", bool2, bool2);
        LIVE_FOLLOW_COVER_PRE_PULLSTREAM = new SettingKey<>("live_follow_cover_pre_pullstream", "关注天窗首次滑动预拉流优化", bool2, bool2, "true:使用预拉流", "false:不使用预拉流");
        LIVE_VBOOST_OPT = new SettingKey<>("live_vboost_opt", "vboost性能加速优化", new C937350aOI(), new C937350aOI());
        LIVE_TOOL_BAR_LOAD_OPT = new SettingKey<>("live_tool_bar_load_opt", "LiveToolbarWidget加载耗时优化", bool2, bool2);
        LIVE_COOPERATION_PARTNER_CARD_ANIMATION_DELAYED_REPORT_TIME = new SettingKey<>("live_cooperation_partner_card_animation_delayed_report_time", "讲解卡动画执行延时上报端监控时间", 200L, 200L);
        LIVE_NEW_PANEL_SWITCH = new SettingKey<>("live_new_panel_switch", "是否使用新面板", bool2, bool2);
        LIVE_ENABLE_LOADING_NEW_ANIMATION = new SettingKey<>("live_enable_loading_new_animation", "直播是否使用新的双色球动画", bool2, bool2);
        LIVE_ENABLE_OPT_LOADING_ANIMATION = new SettingKey<>("live_enable_opt_loading_animation", "优化新的双色球动画", bool, bool);
        LIVE_DOUYIN_STATUS_BAR_CONFIG = new SettingKey<>("live_douyin_status_bar_config", "抖音直播间状态栏与主端保持一致", bool, bool);
        LIVE_TALK_ROOM_LOTTIE_ANIM_OPTIMIZE = new SettingKey<>("live_talk_room_toolbar_icon_optimize", "是否替换聊天室lottie动画", new C0C67(), new C0C67());
        LIVE_ROOM_MICSEAT_UNIFIED_ICON = new SettingKey<>("live_micseat_value_icon_unified", "多人麦位计值Icon统一配置", new C918140ZtJ(), new C918140ZtJ());
        LIVE_GIFT_MULTIPLE_SEND_OPTIMIZE = new SettingKey<>("live_gift_multiple_send_optimize", "多人互动场景送礼优化开关", 7, 7);
        LIVE_MULTI_FAN_TICKET_OPTIMIZE = new SettingKey<>("live_multi_fan_ticket_optimize", "多人麦位计值Icon统一实验", bool, bool);
        LIVE_GIFT_MULTIPLE_SEND_OPTIMIZE_BLOCK_INTERACT = new SettingKey<>("lift_gift_multiple_send_optimize_block_interact", "屏蔽双人聊礼物分值特效", bool2, bool2);
        UNABLE_NAME_EQUALS = new SettingKey<>("unable_name_equals", "button比较时去除name比较", bool, bool);
        VS_PRIVILEGE = new SettingKey<>("vs_privilege", "付费权益包配置", new C07OG(), new C07OG());
        LIVE_SCROLL_SWITCH_CONFIG = new SettingKey<>("live_scroll_switch_item", "直播内流滑动期间切换画面调优", new C918980Zuf(), new C918980Zuf());
        LIVE_REN_QI_BAO = new SettingKey<>("live_renqibao_entrance_config", "人气宝入口和样式控制", new C077X(), new C077X());
        LIVE_AUDIENCE_RESOLUTION_UI = new SettingKey<>("live_audience_resolution_ui_configs", "看播端清晰度选档UI相关的配置", new C1948207dN(), new C1948207dN());
        LIVE_FEATURE_CONFIG = new SettingKey<>("live_feature_config", "直播特征包配置", new LiveFeatureConfig(), new LiveFeatureConfig());
        LIVE_UNIFY_BOX_CONFIG = new SettingKey<>("live_unify_box_setting", "集装箱配置", new LiveUnifyBoxConfig(), new LiveUnifyBoxConfig());
        LIVE_COMMUNITY_FOLD_FIX_CONFIG = new SettingKey<>("live_community_fold_fix_config", "折叠屏修复适配社区配置", new CommunityFoldFixConfig(), new CommunityFoldFixConfig());
        LIVE_ADD_BASE_RESOLUTION_FPS_FEATURE = new SettingKey<>("live_add_base_resolution_fps_feature", "添加当前播放器档位转码基准FPS", bool2, bool2);
        LIVE_VS_FOLD_FIX_CONFIG = new SettingKey<>("live_vs_fold_fix_config", "折叠屏修复适配节目配置", new VSFoldFixConfig(), new VSFoldFixConfig());
        LIVE_FEATURE_EVENT_FILTER_CONFIG = new SettingKey<>("live_feature_event_filter_config", "直播特征包埋点过滤配置", new LiveFeatureEventFilterConfig(), new LiveFeatureEventFilterConfig());
        LIVE_POST_CLIENT_SEQUENCE_CONFIG = new SettingKey<>("live_post_client_sequence_config", "客户端实时特征序列上报配置", new LivePostClientSequenceConfig(), new LivePostClientSequenceConfig());
        LIVE_STRATEGY_FAST_SCROLL_RECG_ROOM_COUNT = new SettingKey<>("live_strategy_fast_scroll_recg_room_count", "内流快滑场景识别参数:房间数量", 0, 0);
        LIVE_AI_ASR_CONFIG = new SettingKey<>("live_ai_asr_config", "直播端智能ASR配置", new LiveAiAsrConfig(), new LiveAiAsrConfig());
        LIVE_AI_HAR = new SettingKey<>("live_ai_har", (Class<LiveHARConfig>) LiveHARConfig.class, "直播HAR配置", new LiveHARConfig(), new LiveHARConfig());
        LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG = new SettingKey<>("live_shuffle_sequence_report_config", "混排实时特征序列上报配置", 1, 1);
        SettingKey<C908550Zdq> settingKey = new SettingKey<>("live_ai_preview_wormhole_config", "直播端智能外流预拉流配置", new C908550Zdq(), new C908550Zdq());
        settingKey.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
        LIVE_AI_PREVIEW_WORMHOLE_CONFIG = settingKey;
        LIVE_STRATEGY_PLATFROM_SETTING_ENABLE = new SettingKey<>("live_strategy_platform_setting_enable", "配置从策略平台下发", bool, bool);
        STRATEGY_INFO_DATA = new SettingKey<>("strategy_info_data", "策略平台配置数据", "", "");
        LIVE_STREAM_DATA_MOCK = new SettingKey<>("live_stream_data_mock", "直播播放器流mock", 0, 0);
        LIVE_LANDSCAPE_SCROLL_ANGLE = new SettingKey<>("live_landscape_scroll_angle", "直播横屏内流滑动角度调整", dValueOf, dValueOf);
        LIVE_MULTI_CAMERA_SERVICES = new SettingKey<>("live_multi_camera_services", "多机位通用服务", bool, bool);
    }

    /* renamed from: com.bytedance.android.live.commonui.LiveSettingKeys$-CC, reason: invalid class name */
    /* loaded from: classes23.dex */
    public final /* synthetic */ class CC {
        static {
            SettingKey<C666240Pxz> settingKey = LiveSettingKeys.LIVE_PLAYER_SMOOTH_ENTER_ROOM;
        }

        public static boolean checkBinaryPos(Integer num, Integer num2) {
            int iIntValue = 1 << (num2.intValue() - 1);
            if ((num.intValue() & iIntValue) == iIntValue) {
                return true;
            }
            return false;
        }
    }
}
