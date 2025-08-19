package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_ENABLE_AUDIENCE_INVITE_FRIENDS extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_AUDIENCE_INVITE_FRIENDS INSTANCE = new LIVE_ENABLE_AUDIENCE_INVITE_FRIENDS();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_AUDIENCE_INVITE_FRIENDS() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_audience_invite_friends", "实验：是否开启聊天室好友邀请", bool, bool);
    }
}
