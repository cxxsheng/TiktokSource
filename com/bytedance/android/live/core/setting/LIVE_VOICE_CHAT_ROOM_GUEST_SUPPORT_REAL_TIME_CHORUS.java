package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_VOICE_CHAT_ROOM_GUEST_SUPPORT_REAL_TIME_CHORUS extends SSettingKey<Boolean> {
    public static final LIVE_VOICE_CHAT_ROOM_GUEST_SUPPORT_REAL_TIME_CHORUS INSTANCE = new LIVE_VOICE_CHAT_ROOM_GUEST_SUPPORT_REAL_TIME_CHORUS();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VOICE_CHAT_ROOM_GUEST_SUPPORT_REAL_TIME_CHORUS() {
        Boolean bool = Boolean.TRUE;
        super("live_voice_chat_room_guest_support_real_time_chorus", "语音房观众是否支持实时合唱", bool, bool);
    }
}
