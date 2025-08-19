package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig;

/* loaded from: classes16.dex */
public final class LIVE_AI_ASR_CONFIG extends SettingKey<LiveAiAsrConfig> {
    public static final LIVE_AI_ASR_CONFIG INSTANCE = new LIVE_AI_ASR_CONFIG();

    public LIVE_AI_ASR_CONFIG() {
        super("live_ai_asr_config", "直播端智能ASR配置", new LiveAiAsrConfig(), new LiveAiAsrConfig());
    }
}
