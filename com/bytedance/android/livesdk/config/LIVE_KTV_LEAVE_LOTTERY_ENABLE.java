package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_KTV_LEAVE_LOTTERY_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_KTV_LEAVE_LOTTERY_ENABLE INSTANCE = new LIVE_KTV_LEAVE_LOTTERY_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_KTV_LEAVE_LOTTERY_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_ktv_leave_lottery_enable", "福袋拦截器开关", bool, bool);
    }
}
