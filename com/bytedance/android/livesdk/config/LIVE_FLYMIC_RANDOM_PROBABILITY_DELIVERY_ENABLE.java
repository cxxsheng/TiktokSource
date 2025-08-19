package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_FLYMIC_RANDOM_PROBABILITY_DELIVERY_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_FLYMIC_RANDOM_PROBABILITY_DELIVERY_ENABLE INSTANCE = new LIVE_FLYMIC_RANDOM_PROBABILITY_DELIVERY_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_FLYMIC_RANDOM_PROBABILITY_DELIVERY_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_flymic_random_probability_delivery_enable", "飞麦礼物是否开启server下发麦位动画", bool, bool);
    }
}
