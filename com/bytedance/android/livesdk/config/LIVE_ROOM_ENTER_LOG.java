package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_ROOM_ENTER_LOG extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_ENTER_LOG INSTANCE = new LIVE_ROOM_ENTER_LOG();

    public LIVE_ROOM_ENTER_LOG() {
        super("live_room_enter_log", "进房日志开关", Boolean.FALSE, Boolean.TRUE);
    }
}
