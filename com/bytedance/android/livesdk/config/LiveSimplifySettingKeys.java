package com.bytedance.android.livesdk.config;

import X.C1GKH;
import X.C914800Znv;
import X.C935950aM2;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes16.dex */
public interface LiveSimplifySettingKeys {
    public static final SettingKey<String> WEBVIEW_MONITOR_SLARDAR_SWITCH_SET = new SettingKey<>("tt_live_saas_webview_monitor_config_slardar_android", "WebView监控Slardar开关", "", "");
    public static final SettingKey<C914800Znv> LIVE_DRAWER_ENTRANCE_REDESIGN = new SettingKey<>("live_drawer_entrance_redesign_config", (Class<Object>) C914800Znv.class, "直播入口引导改版", (Object) null, (Object) null);
    public static final SettingKey<List<String>> CJ_SCHEMA_RISK_INFO_HOSTS = new SettingKey<>("cj_schema_risk_info_hosts", "财经拼接risk_info支持的host", new ArrayList(), new ArrayList());
    public static final SettingKey<Integer> LIVE_GIFT_PANEL_STYLE = new SettingKey<>("live_gift_panel_style", "礼物面板样式", 2, 2, "0:- 线上对照", "1:- 仅tab上移", "2:- 仅tab上移+上下划", "3:- tab上移+上下划 + 下划时隐藏tab栏", "4:- 仅上下划", "5:- 上下划+ 下划时隐藏原下方tab栏");
    public static final SettingKey<PlayerMonitorConfig> LIVE_PLAYER_MONITOR_LOG = new SettingKey<>("live_player_monitor_log", "播放器端监控日志", new PlayerMonitorConfig(), new PlayerMonitorConfig());
    public static final SettingKey<String> LIVE_REDIRECT_CONFIG_URL = new SettingKey<>("webcast_redirect_config_url", "redirect重定向规则接口", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/cdn/api/saas_scheme_config/api.roma.config.json", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/cdn/api/saas_scheme_config/api.roma.config.json");
    public static final SettingKey<Integer> DNS_OPT_METHOD = new SettingKey<>("dns_opt_method", 0, "是否使用节点优选", "0:老版本", "1:新版本");
    public static final SettingKey<Boolean> DNS_OPT_FREE_FLOW_ENABLE = new SettingKey<>("dns_opt_free_flow_enable", Boolean.FALSE, "免流用户是否开启节点优选");
    public static final SettingKey<PlayerShareConfig> LIVE_PLAYER_SHARE_CONFIG = new SettingKey<>("live_player_share_config", "播放器共享配置", new PlayerShareConfig(), new PlayerShareConfig());
    public static final SettingKey<C1GKH> LIVE_LOGSDK_CONFIG = new SettingKey<>("live_logsdk_config", (Class<C1GKH>) C1GKH.class, "日志sdk开关配置", new C1GKH(), C1GKH.LJ());
    public static final SettingKey<C935950aM2> LIVE_SDK_INIT_DURATION_OPT = new SettingKey<>("live_sdk_init_duration_opt", "直播初始化耗时优化", new C935950aM2(), new C935950aM2(), true);
}
