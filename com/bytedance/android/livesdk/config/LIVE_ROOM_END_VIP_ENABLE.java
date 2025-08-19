package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_ROOM_END_VIP_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_END_VIP_ENABLE INSTANCE = new LIVE_ROOM_END_VIP_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ROOM_END_VIP_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_room_end_vip_enable", "直播间结束后用户等待优化功能开启", bool, bool, false);
    }
}
