package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_ROOM_FORCE_LOGIN extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_FORCE_LOGIN INSTANCE = new LIVE_ROOM_FORCE_LOGIN();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ROOM_FORCE_LOGIN() {
        Boolean bool = Boolean.FALSE;
        super("room_enter_user_login_ab", "进房风控强制登录", bool, bool);
    }
}
