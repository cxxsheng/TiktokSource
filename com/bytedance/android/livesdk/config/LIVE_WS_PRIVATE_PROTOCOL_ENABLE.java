package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_WS_PRIVATE_PROTOCOL_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_WS_PRIVATE_PROTOCOL_ENABLE INSTANCE = new LIVE_WS_PRIVATE_PROTOCOL_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_WS_PRIVATE_PROTOCOL_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_ws_private_protocol_enable", "直播长连私有协议开关", bool, bool);
    }
}
