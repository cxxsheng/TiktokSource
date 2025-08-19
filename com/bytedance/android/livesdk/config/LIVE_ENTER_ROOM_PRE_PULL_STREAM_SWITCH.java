package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENTER_ROOM_PRE_PULL_STREAM_SWITCH extends SSettingKey<Boolean> {
    public static final LIVE_ENTER_ROOM_PRE_PULL_STREAM_SWITCH INSTANCE = new LIVE_ENTER_ROOM_PRE_PULL_STREAM_SWITCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENTER_ROOM_PRE_PULL_STREAM_SWITCH() {
        Boolean bool = Boolean.FALSE;
        super("live_enter_room_pre_pull_stream_switch", "直播间进房是否开启预拉流的开关", bool, bool);
    }
}
