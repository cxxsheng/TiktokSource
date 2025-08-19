package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_PROFILE_ENTER_TIMEOUT extends SSettingKey<Long> {
    public static final LIVE_PROFILE_ENTER_TIMEOUT INSTANCE = new LIVE_PROFILE_ENTER_TIMEOUT();

    public LIVE_PROFILE_ENTER_TIMEOUT() {
        super("live_profile_enter_timeout", "资料卡进场等待超时时间，毫秒", 500L, 500L);
    }
}
