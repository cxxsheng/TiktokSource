package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class VOICE_CHAT_ROOM_UPDATE_QUERIER_OPT extends SSettingKey<Boolean> {
    public static final VOICE_CHAT_ROOM_UPDATE_QUERIER_OPT INSTANCE = new VOICE_CHAT_ROOM_UPDATE_QUERIER_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public VOICE_CHAT_ROOM_UPDATE_QUERIER_OPT() {
        Boolean bool = Boolean.TRUE;
        super("voice_chat_room_update_querier_opt", "语音场景切换更新主播合流的Querier", bool, bool);
    }
}
