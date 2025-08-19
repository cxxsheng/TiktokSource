package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_FOLLOW_LOG_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_FOLLOW_LOG_ENABLE INSTANCE = new LIVE_FOLLOW_LOG_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_FOLLOW_LOG_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_follow_log_enable", "关注Log上报开关", bool, bool, true);
    }
}
