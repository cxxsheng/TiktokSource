package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.link.InteractFrequencyConfig;

/* loaded from: classes52.dex */
public final class VIDEO_EQUAL_SWITCH_FREQUENCY_CONFIG extends SSettingKey<InteractFrequencyConfig> {
    public static final VIDEO_EQUAL_SWITCH_FREQUENCY_CONFIG INSTANCE = new VIDEO_EQUAL_SWITCH_FREQUENCY_CONFIG();

    public VIDEO_EQUAL_SWITCH_FREQUENCY_CONFIG() {
        super("video_equal_switch_frequncy_config", "平权浮窗布局切换频控", new InteractFrequencyConfig(), new InteractFrequencyConfig());
    }
}
