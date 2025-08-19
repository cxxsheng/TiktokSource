package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_ENABLE_BYTECAST_PROXY extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_BYTECAST_PROXY INSTANCE = new LIVE_ENABLE_BYTECAST_PROXY();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_BYTECAST_PROXY() {
        Boolean bool = Boolean.TRUE;
        super("live_cast_proxy_enable", "是否使用bytecast投屏代理", bool, bool);
    }
}
