package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.link.LinkRequestMonitorConfig;

/* loaded from: classes52.dex */
public final class INTERACT_REQUEST_MONITOR_CONFIG extends SSettingKey<LinkRequestMonitorConfig> {
    public static final INTERACT_REQUEST_MONITOR_CONFIG INSTANCE = new INTERACT_REQUEST_MONITOR_CONFIG();

    public INTERACT_REQUEST_MONITOR_CONFIG() {
        super("interact_request_monitor_config", "连麦阶段请求监控配置", new LinkRequestMonitorConfig(), new LinkRequestMonitorConfig());
    }
}
