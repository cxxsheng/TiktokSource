package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class FIX_LIVE_FIX_USER_PROFILE_SCHEME extends SSettingKey<Boolean> {
    public static final FIX_LIVE_FIX_USER_PROFILE_SCHEME INSTANCE = new FIX_LIVE_FIX_USER_PROFILE_SCHEME();

    /* JADX WARN: Illegal instructions before constructor call */
    public FIX_LIVE_FIX_USER_PROFILE_SCHEME() {
        Boolean bool = Boolean.TRUE;
        super("fix_live_fix_user_profile_scheme", "上面兜底导致了一个合规问题，这个setting用于取消上面的兜底", bool, bool);
    }
}
