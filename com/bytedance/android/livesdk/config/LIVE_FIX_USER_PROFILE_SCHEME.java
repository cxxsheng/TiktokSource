package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_FIX_USER_PROFILE_SCHEME extends SSettingKey<Boolean> {
    public static final LIVE_FIX_USER_PROFILE_SCHEME INSTANCE = new LIVE_FIX_USER_PROFILE_SCHEME();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_FIX_USER_PROFILE_SCHEME() {
        Boolean bool = Boolean.TRUE;
        super("live_fix_user_profile_scheme", "个人卡scheme，half且在直播间内时才打开半屏", bool, bool, "true开启修正个人卡scheme", "false关闭修正个人卡scheme");
    }
}
