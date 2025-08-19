package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_PROTO_DECODERS_INJECT_WITH_SERVICE_INIT extends SSettingKey<Boolean> {
    public static final LIVE_PROTO_DECODERS_INJECT_WITH_SERVICE_INIT INSTANCE = new LIVE_PROTO_DECODERS_INJECT_WITH_SERVICE_INIT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PROTO_DECODERS_INJECT_WITH_SERVICE_INIT() {
        Boolean bool = Boolean.TRUE;
        super("live_proto_decoders_inject_with_service_init", "ProtoDecoderInjectTask 在 TTLiveSDK#initialize 时机执行", bool, bool);
    }
}
