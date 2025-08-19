package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENABLE_MULTI_LINK_JOIN_ROOM_IN_ADVANCE extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_MULTI_LINK_JOIN_ROOM_IN_ADVANCE INSTANCE = new LIVE_ENABLE_MULTI_LINK_JOIN_ROOM_IN_ADVANCE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_MULTI_LINK_JOIN_ROOM_IN_ADVANCE() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_multi_link_join_room_in_advance", "多人场景建联提前建联优化", bool, bool);
    }
}
