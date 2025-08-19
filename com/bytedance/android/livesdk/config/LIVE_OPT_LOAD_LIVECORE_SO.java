package com.bytedance.android.livesdk.config;

/* loaded from: classes25.dex */
public final class LIVE_OPT_LOAD_LIVECORE_SO extends SSettingKey<Boolean> {
    public static final LIVE_OPT_LOAD_LIVECORE_SO INSTANCE = new LIVE_OPT_LOAD_LIVECORE_SO();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_OPT_LOAD_LIVECORE_SO() {
        Boolean bool = Boolean.TRUE;
        super("live_opt_load_livecore_so", "是否开启livecore加载so加载流程优化", bool, bool);
    }
}
