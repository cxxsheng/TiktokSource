package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_ROOM_CONTROLLER_COST_TIME_MONITOR extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_CONTROLLER_COST_TIME_MONITOR INSTANCE = new LIVE_ROOM_CONTROLLER_COST_TIME_MONITOR();

    public LIVE_ROOM_CONTROLLER_COST_TIME_MONITOR() {
        super("live_room_controller_cost_time_monitor", "进房controller耗时", Boolean.FALSE, Boolean.TRUE, true);
    }
}
