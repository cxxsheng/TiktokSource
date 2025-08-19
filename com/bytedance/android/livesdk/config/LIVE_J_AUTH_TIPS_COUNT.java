package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_J_AUTH_TIPS_COUNT extends SSettingKey<Integer> {
    public static final LIVE_J_AUTH_TIPS_COUNT INSTANCE = new LIVE_J_AUTH_TIPS_COUNT();

    public LIVE_J_AUTH_TIPS_COUNT() {
        super("live_j_auth_tips_count", "J授权消息展示次数限制", 1, 1);
    }
}
