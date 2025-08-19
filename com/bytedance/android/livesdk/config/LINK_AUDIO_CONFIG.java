package com.bytedance.android.livesdk.config;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class LINK_AUDIO_CONFIG extends SSettingKey<Map<String, ? extends String>> {
    public static final LINK_AUDIO_CONFIG INSTANCE = new LINK_AUDIO_CONFIG();

    public LINK_AUDIO_CONFIG() {
        super("link_byte_audio_config", "ByteAudio开关", new LinkedHashMap(), new LinkedHashMap());
    }
}
