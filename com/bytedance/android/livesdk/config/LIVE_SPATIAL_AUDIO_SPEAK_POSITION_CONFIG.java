package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.model.SpatialAudioSpeakPositionConfig;

/* loaded from: classes8.dex */
public final class LIVE_SPATIAL_AUDIO_SPEAK_POSITION_CONFIG extends SSettingKey<SpatialAudioSpeakPositionConfig> {
    public static final LIVE_SPATIAL_AUDIO_SPEAK_POSITION_CONFIG INSTANCE = new LIVE_SPATIAL_AUDIO_SPEAK_POSITION_CONFIG();

    public LIVE_SPATIAL_AUDIO_SPEAK_POSITION_CONFIG() {
        super("live_spatial_audio_speak_position_config", "不同场景下嘉宾和主播在空间音频中的发声位置和朝向信息", new SpatialAudioSpeakPositionConfig(), new SpatialAudioSpeakPositionConfig());
    }
}
