package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_SELF_DISCIPLINE_DISCONNECT_INTERCEPT extends SSettingKey<Boolean> {
    public static final LIVE_SELF_DISCIPLINE_DISCONNECT_INTERCEPT INSTANCE = new LIVE_SELF_DISCIPLINE_DISCONNECT_INTERCEPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SELF_DISCIPLINE_DISCONNECT_INTERCEPT() {
        Boolean bool = Boolean.TRUE;
        super("live_self_discipline_disconnect_intercept", "是否通过拦截连线退出弹窗展示自律时长", bool, bool);
    }
}
