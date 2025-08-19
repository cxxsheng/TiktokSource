package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.model.SpatialAudioListenerPositionConfig;

/* loaded from: classes8.dex */
public final class LIVE_SPATIAL_AUDIO_LISTENER_POSITION_CONFIG extends SSettingKey<SpatialAudioListenerPositionConfig> {
    public static final LIVE_SPATIAL_AUDIO_LISTENER_POSITION_CONFIG INSTANCE = new LIVE_SPATIAL_AUDIO_LISTENER_POSITION_CONFIG();

    public LIVE_SPATIAL_AUDIO_LISTENER_POSITION_CONFIG() {
        super("live_spatial_audio_listener_position_config", "不同场景下观众在空间音频中的位置和朝向信息", new SpatialAudioListenerPositionConfig(), new SpatialAudioListenerPositionConfig());
    }
}
