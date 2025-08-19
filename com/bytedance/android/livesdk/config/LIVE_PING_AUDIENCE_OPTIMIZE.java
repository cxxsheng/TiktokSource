package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_PING_AUDIENCE_OPTIMIZE extends SSettingKey<Boolean> {
    public static final LIVE_PING_AUDIENCE_OPTIMIZE INSTANCE = new LIVE_PING_AUDIENCE_OPTIMIZE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PING_AUDIENCE_OPTIMIZE() {
        Boolean bool = Boolean.TRUE;
        super("live_ping_audience_optimize", "观众端ping接口优化", bool, bool);
    }
}
