package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_MINI_APP_USE_MESSAGE extends SSettingKey<Boolean> {
    public static final LIVE_MINI_APP_USE_MESSAGE INSTANCE = new LIVE_MINI_APP_USE_MESSAGE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MINI_APP_USE_MESSAGE() {
        Boolean bool = Boolean.FALSE;
        super("live_mini_app_user_message", "小程序和电商互斥依赖消息", bool, bool);
    }
}
