package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_END_DYNAMIC extends SSettingKey<Boolean> {
    public static final LIVE_END_DYNAMIC INSTANCE = new LIVE_END_DYNAMIC();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_END_DYNAMIC() {
        Boolean bool = Boolean.FALSE;
        super("live_end_dynamic", "关播页开启动态加载机制", bool, bool);
    }
}
