package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_QUICK_INTERACT_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_QUICK_INTERACT_ENABLE INSTANCE = new LIVE_QUICK_INTERACT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_QUICK_INTERACT_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_quick_interact_enable", "是否开启快捷互动能力", bool, bool);
    }
}
