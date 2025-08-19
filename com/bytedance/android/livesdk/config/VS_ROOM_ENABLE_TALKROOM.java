package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class VS_ROOM_ENABLE_TALKROOM extends SSettingKey<Boolean> {
    public static final VS_ROOM_ENABLE_TALKROOM INSTANCE = new VS_ROOM_ENABLE_TALKROOM();

    /* JADX WARN: Illegal instructions before constructor call */
    public VS_ROOM_ENABLE_TALKROOM() {
        Boolean bool = Boolean.TRUE;
        super("vs_room_enable_talkroom", "vs直播间聊天室布局加载开关", bool, bool);
    }
}
