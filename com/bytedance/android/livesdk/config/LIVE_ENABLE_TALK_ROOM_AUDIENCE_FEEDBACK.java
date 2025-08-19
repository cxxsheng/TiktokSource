package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENABLE_TALK_ROOM_AUDIENCE_FEEDBACK extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_TALK_ROOM_AUDIENCE_FEEDBACK INSTANCE = new LIVE_ENABLE_TALK_ROOM_AUDIENCE_FEEDBACK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_TALK_ROOM_AUDIENCE_FEEDBACK() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_audience_feedback_in_chat_room", "直播间聊天室嘉宾侧是否开启反馈入口", bool, bool);
    }
}
