package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_RANK_API_FETCH_USE_UPLINK extends SSettingKey<Boolean> {
    public static final LIVE_RANK_API_FETCH_USE_UPLINK INSTANCE = new LIVE_RANK_API_FETCH_USE_UPLINK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_RANK_API_FETCH_USE_UPLINK() {
        Boolean bool = Boolean.FALSE;
        super("live_rank_api_fetch_use_uplink", "榜单api请求用上行uplink发送", bool, bool);
    }
}
