package com.bytedance.android.live.commonui;

import X.C06FQ;
import X.C07C1;
import X.C07FN;
import X.C19758212Cb;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.PrivilegeResolutionAnimConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes35.dex */
public interface LiveConfigSettingKeys {
    public static final SettingKey<String> LIVE_STAR_WISH_OPEN_PANEL_SCHEMA;
    public static final SettingKey<String[]> LIVE_STRATEGY_DETAIL_LOG_FILTER;
    public static final SettingKey<Map<String, Map<String, String>>> LIVE_STRATEGY_FILTER_CONFIG;
    public static final SettingKey<Map<String, Map<String, String>>> LIVE_STRATEGY_FILTER_CONFIG_V2;
    public static final SettingKey<Boolean> LIVE_STRATEGY_UPDATE_REPORT_ENABLE;
    public static final SettingKey<Boolean> LIZ;

    static {
        Boolean bool = Boolean.TRUE;
        new SettingKey("red_dot_rule_switch", bool, "黄点规范开关");
        new SettingKey("live_popup_strategy_setting_enable", "直播气泡管理策略添加功能开关", bool, bool, "true:开启", "false:关闭");
        new SettingKey("match_room_land_animutil_listen_focuschange", "赛事直播间横屏动画压缩工具是否监听焦点变化并兜底", bool, bool);
        new SettingKey("ttlive_panel_exception_info_enable", "面板异常信息Id抓捕开关", bool, bool);
        new SettingKey("live_land_pannel_remove_fits_system_window", "横屏面板移除fitsSystemWindow", bool, bool);
        new SettingKey("live_popup_service_enable", "面板下拉关闭功能开关", bool, bool);
        new SettingKey("enable_pad_orientation_sensor_listener_andorid", "pad场景监听横竖屏变化的开关兜底", bool, bool);
        new SettingKey("multi_anchor_team_pk_pad_show_opt_for_guest", "主播连线组队PK观众端pad展示优化", bool, bool);
        new SettingKey("ttlive_pad_setting_mock", "pad 的setting 模拟", 0, 0);
        Boolean bool2 = Boolean.FALSE;
        new SettingKey("ttlive_pad_opt_disable_control", "兜底关掉直播pad优化的开关，默认关着的，打开了就回滚", bool2, bool2);
        new SettingKey("live_fold_screen_device_manufacture_list", "折叠屏机型白名单", (ArrayList) Arrays.asList("SAMSUNG", "HONOR", "VIVO"), new ArrayList());
        new SettingKey("live_fold_screen_device_list", "折叠屏设备白名单", new C19758212Cb(), new C19758212Cb());
        new SettingKey("live_huawei_fold_screen_device_list", "华为折叠屏设备白名单", (ArrayList) Arrays.asList("RLI-AN00", "TAH-AN00m", "TAH-AN00", "TAH-N29", "TAH-N29m", "RLI-N29", "RHA-AN00m", "RHA-N29m"), new ArrayList());
        new SettingKey("live_samsung_fold_screen_device_list", "三星折叠屏设备白名单", (ArrayList) Arrays.asList(new String[0]), new ArrayList());
        new SettingKey("live_ecommerce_818_anchor_list", Collections.singletonList("94507208961"), "横屏新版布局样式的主播白名单");
        new SettingKey("live_landscape_support_more_live_drawer", "直播横屏更多直播入口", bool2, bool2);
        new SettingKey("live_landscape_opt_config_v2", "横屏体验优化配置V2", new C06FQ(), new C06FQ());
        new SettingKey("live_landscape_opt_config", "横屏体验框架优化配置", new C07C1(), new C07C1());
        LIZ = new SettingKey<>("live_sdk_view_nita", "直播接入view预加载框架nita", bool2, bool2);
        new SettingKey("live_landscape_performance_monitor", "直播横屏场景性能指标监控", 10, 0);
        new SettingKey("live_red_dot_show_version_duration", 3, "升级app黄点规范版本限制");
        new SettingKey("live_red_dot_show_version_duration_for_install", 1, "新安装app黄点规范版本限制");
        new SettingKey("ttlive_public_screen_edge_enable_offscreen_render", "公屏区礼物托盘遮罩启用离屏渲染", bool, bool);
        new SettingKey("ttlive_anchor_share_mini_app_release_sensitive_permission", "直播分享小程序时释放合规权限", bool, bool);
        new SettingKey("live_anchor_perception_of_fans_badge_enable", "主播粉丝看播感知-是否展示朋友/粉丝勋章", bool2, bool2);
        new SettingKey("live_anchor_pause_log_depth", "主播暂停日志记录深度", 0, 0);
        new SettingKey("live_follow_anchorself_enable", "主播观看自己直播间，不展示关注按钮", bool2, bool2);
        new SettingKey("live_enable_team_fight_video_toolbar", "视频团战toolbar入口开关", bool2, bool2);
        new SettingKey("live_enable_team_fight_audio_toolbar", "语音团战toolbar入口开关", bool2, bool2);
        new SettingKey("live_new_gift_score_interact_view", "麦位礼物分值是否使用新的互动view兜底开关", bool, bool);
        new SettingKey("enable_resizable_image", "启用resizable-imageloader", bool, bool);
        new SettingKey("enable_resizable_recycle_bitmap", "启用resizable-imageloader bitmap回收", bool, bool);
        new SettingKey("live_long_press_dislike", "直播间满意度反馈相关配置", new C07FN(), new C07FN());
        new SettingKey("live_switch_button_no_barriar", "继承LiveSwitchButton的View无障碍适配", bool, bool);
        new SettingKey("live_strategy_forbidden_factor_setting", "策略SDK禁止上报因子配置", new String[0], new String[0]);
        LIVE_STRATEGY_FILTER_CONFIG = new SettingKey<>("live_strategy_filter_config", "策略埋点过滤配置", new HashMap(), new HashMap());
        LIVE_STRATEGY_FILTER_CONFIG_V2 = new SettingKey<>("live_strategy_filter_config_v2", "策略埋点过滤配置V2", new HashMap(), new HashMap());
        LIVE_STRATEGY_DETAIL_LOG_FILTER = new SettingKey<>("live_strategy_detail_log_filter", "策略ID列表过滤配置", new String[0], new String[0]);
        LIVE_STRATEGY_UPDATE_REPORT_ENABLE = new SettingKey<>("live_strategy_update_report_enable", "策略平台监听日志上报", bool2, bool2);
        Long lValueOf = Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        new SettingKey("live_handle_log_interval", "策略SDK监控handle处理耗时日志上报", lValueOf, lValueOf);
        LIVE_STAR_WISH_OPEN_PANEL_SCHEMA = new SettingKey<>("star_wish_open_panel_schema", "星愿瓶玩法开启面板schema", "sslocal://webcast_lynxview?type=popup&gravity=bottom&height=454&radius=20&disable_input_scroll=1&url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fdynamic_star_wish_lynx_douyin%2Fpages%2Fstar_wish_open_panel%2Ftemplate.js%3Fbusiness_type%3DstarWish", "sslocal://webcast_lynxview?type=popup&gravity=bottom&height=454&radius=20&disable_input_scroll=1&url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fdynamic_star_wish_lynx_douyin%2Fpages%2Fstar_wish_open_panel%2Ftemplate.js%3Fbusiness_type%3DstarWish");
        new SettingKey("live_privilege_resolution_anime", "权益清晰度切换动画", new PrivilegeResolutionAnimConfig(), new PrivilegeResolutionAnimConfig());
        new SettingKey("live_paid_scope_lazy_init", "付费Scope服务按需加载", bool, bool);
    }
}
