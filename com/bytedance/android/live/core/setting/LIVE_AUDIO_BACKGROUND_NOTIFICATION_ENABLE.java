package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_BACKGROUND_NOTIFICATION_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_AUDIO_BACKGROUND_NOTIFICATION_ENABLE INSTANCE = new LIVE_AUDIO_BACKGROUND_NOTIFICATION_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIO_BACKGROUND_NOTIFICATION_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_background_notification_enable", "语音直播后台播放通知开关", bool, bool);
    }
}
