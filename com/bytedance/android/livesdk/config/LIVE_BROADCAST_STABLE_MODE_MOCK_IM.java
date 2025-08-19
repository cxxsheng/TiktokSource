package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_BROADCAST_STABLE_MODE_MOCK_IM extends SSettingKey<Boolean> {
    public static final LIVE_BROADCAST_STABLE_MODE_MOCK_IM INSTANCE = new LIVE_BROADCAST_STABLE_MODE_MOCK_IM();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BROADCAST_STABLE_MODE_MOCK_IM() {
        Boolean bool = Boolean.FALSE;
        super("live_broadcast_stable_mode_mock_im", "开播稳定mock测试关播时不关闭IM", bool, bool);
    }
}
