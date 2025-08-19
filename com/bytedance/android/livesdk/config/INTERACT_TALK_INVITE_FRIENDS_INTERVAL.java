package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class INTERACT_TALK_INVITE_FRIENDS_INTERVAL extends SSettingKey<Integer> {
    public static final INTERACT_TALK_INVITE_FRIENDS_INTERVAL INSTANCE = new INTERACT_TALK_INVITE_FRIENDS_INTERVAL();

    public INTERACT_TALK_INVITE_FRIENDS_INTERVAL() {
        super("interact_talk_invite_friends_interval", "聊天室强触达两次邀请同一用户最短间隔", 300, 300);
    }
}
