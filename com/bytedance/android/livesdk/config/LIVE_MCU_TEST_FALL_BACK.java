package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_MCU_TEST_FALL_BACK extends SSettingKey<Boolean> {
    public static final LIVE_MCU_TEST_FALL_BACK INSTANCE = new LIVE_MCU_TEST_FALL_BACK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MCU_TEST_FALL_BACK() {
        Boolean bool = Boolean.FALSE;
        super("live_mcu_test_fall_back", "跨房厅战公共流超时回退跨房流测试", bool, bool);
    }
}
