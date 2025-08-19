package com.bytedance.android.livesdk.config;

/* loaded from: classes25.dex */
public final class LIVE_ENABLE_BROADCAST_CUSTOM_TOAST extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_BROADCAST_CUSTOM_TOAST INSTANCE = new LIVE_ENABLE_BROADCAST_CUSTOM_TOAST();

    public LIVE_ENABLE_BROADCAST_CUSTOM_TOAST() {
        super("live_enable_broadcast_custom_toast", Boolean.FALSE, "开播失败是否使用自定义提示");
    }
}
