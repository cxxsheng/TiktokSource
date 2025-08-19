package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class AUDIENCE_CAST_STATE_OPT extends SSettingKey<Boolean> {
    public static final AUDIENCE_CAST_STATE_OPT INSTANCE = new AUDIENCE_CAST_STATE_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public AUDIENCE_CAST_STATE_OPT() {
        Boolean bool = Boolean.TRUE;
        super("audience_cast_state_opt", "观众投屏状态处理优化 默认开启", bool, bool);
    }
}
