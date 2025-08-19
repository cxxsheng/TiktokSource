package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_MIC_ROOM_ENABLE_LINK_GUEST_OPT extends SSettingKey<Boolean> {
    public static final LIVE_MIC_ROOM_ENABLE_LINK_GUEST_OPT INSTANCE = new LIVE_MIC_ROOM_ENABLE_LINK_GUEST_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MIC_ROOM_ENABLE_LINK_GUEST_OPT() {
        Boolean bool = Boolean.TRUE;
        super("live_mic_room_enable_link_guest_opt", "麦序房是否开启连线嘉宾重新进入过滤", bool, bool);
    }
}
