package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_BLOCK_CODE_OPT extends SSettingKey<Boolean> {
    public static final LIVE_BLOCK_CODE_OPT INSTANCE = new LIVE_BLOCK_CODE_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BLOCK_CODE_OPT() {
        Boolean bool = Boolean.FALSE;
        super("live_block_code_opt", "比较零散的耗时逻辑优化", bool, bool);
    }
}
