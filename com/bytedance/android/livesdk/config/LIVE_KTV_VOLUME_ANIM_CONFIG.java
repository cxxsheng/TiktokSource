package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_KTV_VOLUME_ANIM_CONFIG extends SSettingKey<KtvAudioVolumeAnimConfig> {
    public static final LIVE_KTV_VOLUME_ANIM_CONFIG INSTANCE = new LIVE_KTV_VOLUME_ANIM_CONFIG();

    public LIVE_KTV_VOLUME_ANIM_CONFIG() {
        super("live_interact_ktv_bigparty_sound_animation_config", "KTV声波动效", new KtvAudioVolumeAnimConfig(), new KtvAudioVolumeAnimConfig());
    }
}
