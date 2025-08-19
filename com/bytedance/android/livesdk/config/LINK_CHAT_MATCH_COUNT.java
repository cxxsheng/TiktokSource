package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LINK_CHAT_MATCH_COUNT extends SSettingKey<Long> {
    public static final LINK_CHAT_MATCH_COUNT INSTANCE = new LINK_CHAT_MATCH_COUNT();

    public LINK_CHAT_MATCH_COUNT() {
        super("audience_interact_match_api_max_request_count", "最大匹配次数", 3600L, 3600L);
    }
}
