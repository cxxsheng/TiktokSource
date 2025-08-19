package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.interactivity.degrade.InteractivityDegradeSettingConfig;

/* loaded from: classes27.dex */
public final class LIVE_INTERACTIVITY_DEGRADE_SETTING_CONFIG extends SSettingKey<InteractivityDegradeSettingConfig> {
    public static final LIVE_INTERACTIVITY_DEGRADE_SETTING_CONFIG INSTANCE = new LIVE_INTERACTIVITY_DEGRADE_SETTING_CONFIG();

    public LIVE_INTERACTIVITY_DEGRADE_SETTING_CONFIG() {
        super("live_interactivity_degrade_setting_config", "互动降级配置", new InteractivityDegradeSettingConfig(), new InteractivityDegradeSettingConfig());
    }
}
