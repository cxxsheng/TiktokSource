package com.bytedance.android.livesdk.config;

import X.C1GYW;
import X.C935360aL5;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.model.PlayerInnerDrawerConfig;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes16.dex */
public interface LiveConfigSimplifySettingKeys {
    public static final SettingKey<Boolean> LIVE_ALLOW_RESGITER_GECKO_RESOURCE;
    public static final SettingKey<String> LIVE_CERT_CAMERA_EXPLAIN;
    public static final SettingKey<Boolean> LIVE_CERT_ENABLE_SHOW_MASK;
    public static final SettingKey<String> LIVE_CERT_MICROPHONE_EXPLAIN;
    public static final SettingKey<String> LIVE_CERT_STORAGW_EXPLAIN;
    public static final SettingKey<Boolean> LIVE_ONLINE_EMOJI_ENABLE;
    public static final SettingKey<Integer> LIVE_PERFORMANCE_SAMPLE_RATE;
    public static final SettingKey<C935360aL5> LIVE_PERFORMANCE_SETTING;
    public static final SettingKey<C1GYW> LIVE_WEBVIEW_MONITOR_CONFIG = new SettingKey<>("saas_webcast_monitor_config", "webview/lynx monitor 配置", new C1GYW(), new C1GYW());
    public static final SettingKey<PlayerInnerDrawerConfig> PLAYER_INNER_DRAW_CONFIG = new SettingKey<>("live_inner_draw_player_config", "内流播放器配置", new PlayerInnerDrawerConfig(), new PlayerInnerDrawerConfig());
    public static final SettingKey<Boolean> ROOM_INJECT_FRAMEWORK_DEBUG;
    public static final SettingKey<Map<String, String>> SCHEMA_ENTRY;

    static {
        Boolean bool = Boolean.TRUE;
        ROOM_INJECT_FRAMEWORK_DEBUG = new SettingKey<>("enable_room_inject_framework_debug", "local test controller环境检查", bool, bool);
        LIVE_CERT_ENABLE_SHOW_MASK = new SettingKey<>("live_cert_enable_show_mask", "是否展示mask", bool, bool);
        LIVE_CERT_CAMERA_EXPLAIN = new SettingKey<>("live_cert_camera_explain", "相机权限说明", "用于拍照、录制视频、视频通话、直播、扫一扫及实名认证场景下的校验", "用于拍照、录制视频、视频通话、直播、扫一扫及实名认证场景下的校验");
        LIVE_CERT_MICROPHONE_EXPLAIN = new SettingKey<>("live_cert_microphone_explain", "麦克风权限说明", "用于拍摄、直播、视频或语音通话等录音或通讯场景", "用于拍摄、直播、视频或语音通话等录音或通讯场景");
        LIVE_CERT_STORAGW_EXPLAIN = new SettingKey<>("live_cert_storagw_explain", "存储权限说明", "用于app写入/下载/保存/读取/修改、删除图片、视频、文件、崩溃日志等信息", "用于app写入/下载/保存/读取/修改、删除图片、视频、文件、崩溃日志等信息");
        SCHEMA_ENTRY = new SettingKey<>("schema_entry", new TypeToken<Map<String, String>>() { // from class: X.0aM5
        }.getType(), new HashMap());
        LIVE_ONLINE_EMOJI_ENABLE = new SettingKey<>("live_online_emoji_enable", "", bool, bool);
        LIVE_PERFORMANCE_SAMPLE_RATE = new SettingKey<>("live_performance_sample_rate", 300, "设置采样频率");
        LIVE_ALLOW_RESGITER_GECKO_RESOURCE = new SettingKey<>("live_allow_resgiter_gecko_resource", "是否注册直播gecko，通过冷启队列下载资源", bool, bool);
        LIVE_PERFORMANCE_SETTING = new SettingKey<>("live_performance_setting", "直播性能监控的设置", new C935360aL5(), new C935360aL5());
    }
}
