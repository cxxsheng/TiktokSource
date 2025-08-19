package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENABLE_FIX_LIVE_END extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_FIX_LIVE_END INSTANCE = new LIVE_ENABLE_FIX_LIVE_END();

    public LIVE_ENABLE_FIX_LIVE_END() {
        super("live_enable_fix_live_end", Boolean.FALSE, "直播是否启用修复小米9不显示直播结束弹窗的方案", "false:不启用", "true:启用");
    }
}
