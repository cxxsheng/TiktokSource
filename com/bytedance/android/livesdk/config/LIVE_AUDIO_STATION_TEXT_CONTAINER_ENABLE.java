package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_STATION_TEXT_CONTAINER_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_AUDIO_STATION_TEXT_CONTAINER_ENABLE INSTANCE = new LIVE_AUDIO_STATION_TEXT_CONTAINER_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIO_STATION_TEXT_CONTAINER_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_audio_station_text_container_enable", "语音电台文字容器实验", bool, bool);
    }
}
