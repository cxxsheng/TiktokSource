package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM INSTANCE = new LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_control_client_mix_stream", "是否支持配置端上选择合流方式", bool, bool);
    }
}
