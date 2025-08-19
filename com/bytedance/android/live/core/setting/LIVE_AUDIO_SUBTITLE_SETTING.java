package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.LiveAudioSubtitleSetting;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_SUBTITLE_SETTING extends SSettingKey<LiveAudioSubtitleSetting> {
    public static final LIVE_AUDIO_SUBTITLE_SETTING INSTANCE = new LIVE_AUDIO_SUBTITLE_SETTING();

    public LIVE_AUDIO_SUBTITLE_SETTING() {
        super("live_audio_subtitle_setting", "语音聊天室实时字幕开关", new LiveAudioSubtitleSetting(), new LiveAudioSubtitleSetting());
    }
}
