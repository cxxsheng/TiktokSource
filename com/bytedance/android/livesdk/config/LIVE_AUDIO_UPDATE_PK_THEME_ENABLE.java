package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_UPDATE_PK_THEME_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_AUDIO_UPDATE_PK_THEME_ENABLE INSTANCE = new LIVE_AUDIO_UPDATE_PK_THEME_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIO_UPDATE_PK_THEME_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_audio_update_pk_theme_enable", "语音电台PK场景下更新主题", bool, bool);
    }
}
