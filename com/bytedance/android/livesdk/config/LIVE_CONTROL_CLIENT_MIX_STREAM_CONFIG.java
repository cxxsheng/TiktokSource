package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_CONTROL_CLIENT_MIX_STREAM_CONFIG extends SSettingKey<Boolean> {
    public static final LIVE_CONTROL_CLIENT_MIX_STREAM_CONFIG INSTANCE = new LIVE_CONTROL_CLIENT_MIX_STREAM_CONFIG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CONTROL_CLIENT_MIX_STREAM_CONFIG() {
        Boolean bool = Boolean.FALSE;
        super("live_client_mix_stream", "端上配置是否客户端合流", bool, bool);
    }
}
