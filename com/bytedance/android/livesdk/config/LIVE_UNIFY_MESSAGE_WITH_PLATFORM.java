package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_UNIFY_MESSAGE_WITH_PLATFORM extends SSettingKey<Boolean> {
    public static final LIVE_UNIFY_MESSAGE_WITH_PLATFORM INSTANCE = new LIVE_UNIFY_MESSAGE_WITH_PLATFORM();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_UNIFY_MESSAGE_WITH_PLATFORM() {
        Boolean bool = Boolean.TRUE;
        super("live_unify_message_with_platform", "是否支持平台化统一通道", bool, bool);
    }
}
