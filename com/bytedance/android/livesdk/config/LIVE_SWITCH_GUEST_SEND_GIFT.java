package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_SWITCH_GUEST_SEND_GIFT extends SSettingKey<Boolean> {
    public static final LIVE_SWITCH_GUEST_SEND_GIFT INSTANCE = new LIVE_SWITCH_GUEST_SEND_GIFT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SWITCH_GUEST_SEND_GIFT() {
        Boolean bool = Boolean.FALSE;
        super("live_switch_guest_send_gift", "允许观众给嘉宾送礼规则页按钮开关", bool, bool);
    }
}
