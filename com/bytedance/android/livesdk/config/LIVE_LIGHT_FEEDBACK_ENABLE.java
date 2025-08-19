package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_LIGHT_FEEDBACK_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_LIGHT_FEEDBACK_ENABLE INSTANCE = new LIVE_LIGHT_FEEDBACK_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LIGHT_FEEDBACK_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_feedback_enable", "满意度轻交互功能开关", bool, bool);
    }
}
