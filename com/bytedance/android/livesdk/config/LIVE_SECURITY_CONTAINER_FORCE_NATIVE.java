package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_SECURITY_CONTAINER_FORCE_NATIVE extends SSettingKey<Boolean> {
    public static final LIVE_SECURITY_CONTAINER_FORCE_NATIVE INSTANCE = new LIVE_SECURITY_CONTAINER_FORCE_NATIVE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SECURITY_CONTAINER_FORCE_NATIVE() {
        Boolean bool = Boolean.FALSE;
        super("live_security_container_force_native", "直播安全容器强制使用原生", bool, bool, false);
    }
}
