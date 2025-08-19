package com.bytedance.android.livesdk.config;

/* loaded from: classes40.dex */
public final class WS_TIMEOUT_DEBUG_ENABLE extends SSettingKey<Boolean> {
    public static final WS_TIMEOUT_DEBUG_ENABLE INSTANCE = new WS_TIMEOUT_DEBUG_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public WS_TIMEOUT_DEBUG_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("ws_timeout_debug_enable", "消息长连超时调试开关", bool, bool);
    }
}
