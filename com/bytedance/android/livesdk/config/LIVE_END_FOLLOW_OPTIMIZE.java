package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_END_FOLLOW_OPTIMIZE extends SSettingKey<Boolean> {
    public static final LIVE_END_FOLLOW_OPTIMIZE INSTANCE = new LIVE_END_FOLLOW_OPTIMIZE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_END_FOLLOW_OPTIMIZE() {
        Boolean bool = Boolean.TRUE;
        super("live_end_follow_optimize", "关播页默认去掉关注按钮", bool, bool);
    }
}
