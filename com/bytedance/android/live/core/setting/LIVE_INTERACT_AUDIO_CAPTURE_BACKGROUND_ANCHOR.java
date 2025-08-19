package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes34.dex */
public final class LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_ANCHOR extends SSettingKey<Boolean> {
    public static final LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_ANCHOR INSTANCE = new LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_ANCHOR();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_ANCHOR() {
        Boolean bool = Boolean.FALSE;
        super("live_interact_audio_capture_background_anchor", "主播侧退后台是否采集音频", bool, bool);
    }
}
