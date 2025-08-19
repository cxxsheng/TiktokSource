package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_ENABLE_SERVER_CONTROL_MESSAGE extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_SERVER_CONTROL_MESSAGE INSTANCE = new LIVE_ENABLE_SERVER_CONTROL_MESSAGE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_SERVER_CONTROL_MESSAGE() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_server_control_message", "右上角人数统一口径消息重构", bool, bool);
    }
}
