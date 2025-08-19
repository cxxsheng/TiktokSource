package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_SAFE_CREATE_LIVE_CORE_CLIENT extends SSettingKey<Boolean> {
    public static final LIVE_SAFE_CREATE_LIVE_CORE_CLIENT INSTANCE = new LIVE_SAFE_CREATE_LIVE_CORE_CLIENT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SAFE_CREATE_LIVE_CORE_CLIENT() {
        Boolean bool = Boolean.TRUE;
        super("live_safe_create_live_core_client", "临时: 保护LiveClientClient被创建多次的情况", bool, bool);
    }
}
