package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_ENABLE_STOP_PLAYER_AFTER_LOSS_AUDIO_FOCUS extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_STOP_PLAYER_AFTER_LOSS_AUDIO_FOCUS INSTANCE = new LIVE_ENABLE_STOP_PLAYER_AFTER_LOSS_AUDIO_FOCUS();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_STOP_PLAYER_AFTER_LOSS_AUDIO_FOCUS() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_stop_player_after_loss_audio_focus", "是否开启失去音频焦点10秒后关闭播放器的功能，默认开启", bool, bool);
    }
}
