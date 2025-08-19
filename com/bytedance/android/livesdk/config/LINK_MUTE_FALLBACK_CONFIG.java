package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LINK_MUTE_FALLBACK_CONFIG extends SSettingKey<MuteFallbackConfig> {
    public static final LINK_MUTE_FALLBACK_CONFIG INSTANCE = new LINK_MUTE_FALLBACK_CONFIG();

    public LINK_MUTE_FALLBACK_CONFIG() {
        super("link_mute_fallback_config", "静音异常兜底配置", new MuteFallbackConfig(), new MuteFallbackConfig());
    }
}
