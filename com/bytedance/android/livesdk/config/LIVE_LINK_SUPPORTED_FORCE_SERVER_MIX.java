package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_LINK_SUPPORTED_FORCE_SERVER_MIX extends SSettingKey<Boolean> {
    public static final LIVE_LINK_SUPPORTED_FORCE_SERVER_MIX INSTANCE = new LIVE_LINK_SUPPORTED_FORCE_SERVER_MIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINK_SUPPORTED_FORCE_SERVER_MIX() {
        Boolean bool = Boolean.TRUE;
        super("live_link_supported_force_server_mix", "多人场景是否支持强制服务端合流", bool, bool);
    }
}
