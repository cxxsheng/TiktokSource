package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdkapi.model.AVMonitorLogConfig;

/* loaded from: classes8.dex */
public final class MULTI_LINK_AV_MONITOR_LOG_CONFIG extends SSettingKey<AVMonitorLogConfig> {
    public static final MULTI_LINK_AV_MONITOR_LOG_CONFIG INSTANCE = new MULTI_LINK_AV_MONITOR_LOG_CONFIG();

    public MULTI_LINK_AV_MONITOR_LOG_CONFIG() {
        super("multi_link_av_monitor_log_config", "多人场景音频链路埋点配置", new AVMonitorLogConfig(), new AVMonitorLogConfig());
    }
}
