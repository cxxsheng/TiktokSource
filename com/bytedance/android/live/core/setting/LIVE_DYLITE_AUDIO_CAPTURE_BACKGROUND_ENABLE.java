package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_DYLITE_AUDIO_CAPTURE_BACKGROUND_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_DYLITE_AUDIO_CAPTURE_BACKGROUND_ENABLE INSTANCE = new LIVE_DYLITE_AUDIO_CAPTURE_BACKGROUND_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_DYLITE_AUDIO_CAPTURE_BACKGROUND_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_dylite_audio_capture_background_enable", "抖音极速版语音直播退后台是否采集音频", bool, bool);
    }
}
