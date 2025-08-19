package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_FAST_MATCH_V4_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_FAST_MATCH_V4_ENABLE INSTANCE = new LIVE_FAST_MATCH_V4_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_FAST_MATCH_V4_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_fast_match_opt_v4_enabled", "是否开启快速匹配四期优化", bool, bool);
    }
}
