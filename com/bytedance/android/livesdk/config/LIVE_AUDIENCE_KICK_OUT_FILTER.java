package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_AUDIENCE_KICK_OUT_FILTER extends SSettingKey<Boolean> {
    public static final LIVE_AUDIENCE_KICK_OUT_FILTER INSTANCE = new LIVE_AUDIENCE_KICK_OUT_FILTER();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIENCE_KICK_OUT_FILTER() {
        Boolean bool = Boolean.TRUE;
        super("live_audience_kick_out_filter", "feed 预拉流踢出过滤", bool, bool);
    }
}
