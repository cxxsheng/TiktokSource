package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_BIG_PARTY_ENABLE_FAST_MATCH extends SSettingKey<Boolean> {
    public static final LIVE_BIG_PARTY_ENABLE_FAST_MATCH INSTANCE = new LIVE_BIG_PARTY_ENABLE_FAST_MATCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BIG_PARTY_ENABLE_FAST_MATCH() {
        Boolean bool = Boolean.TRUE;
        super("live_big_party_enable_fast_match", "是否开启视频聊天室快速匹配", bool, bool);
    }
}
