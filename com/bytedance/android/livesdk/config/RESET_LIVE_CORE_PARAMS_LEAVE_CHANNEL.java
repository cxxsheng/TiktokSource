package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class RESET_LIVE_CORE_PARAMS_LEAVE_CHANNEL extends SSettingKey<Boolean> {
    public static final RESET_LIVE_CORE_PARAMS_LEAVE_CHANNEL INSTANCE = new RESET_LIVE_CORE_PARAMS_LEAVE_CHANNEL();

    /* JADX WARN: Illegal instructions before constructor call */
    public RESET_LIVE_CORE_PARAMS_LEAVE_CHANNEL() {
        Boolean bool = Boolean.TRUE;
        super("live_core_reset_params_leave_channel", "下麦时重置LiveCore参数新方式", bool, bool);
    }
}
