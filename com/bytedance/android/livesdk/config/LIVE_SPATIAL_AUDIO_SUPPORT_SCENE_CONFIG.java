package com.bytedance.android.livesdk.config;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class LIVE_SPATIAL_AUDIO_SUPPORT_SCENE_CONFIG extends SSettingKey<Map<String, ? extends Double>> {
    public static final LIVE_SPATIAL_AUDIO_SUPPORT_SCENE_CONFIG INSTANCE = new LIVE_SPATIAL_AUDIO_SUPPORT_SCENE_CONFIG();

    public LIVE_SPATIAL_AUDIO_SUPPORT_SCENE_CONFIG() {
        super("live_spatial_audio_enable_config", "空间音频支持场景列表", new LinkedHashMap(), new LinkedHashMap());
    }
}
