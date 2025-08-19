package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_ROOM_BATTLE_ENABLE_RTC_MCU extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_BATTLE_ENABLE_RTC_MCU INSTANCE = new LIVE_ROOM_BATTLE_ENABLE_RTC_MCU();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ROOM_BATTLE_ENABLE_RTC_MCU() {
        Boolean bool = Boolean.TRUE;
        super("live_room_battle_enable_rtc_mcu", "跨房厅战使用mcu方案", bool, bool);
    }
}
