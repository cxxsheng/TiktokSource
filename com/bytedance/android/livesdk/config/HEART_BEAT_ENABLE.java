package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class HEART_BEAT_ENABLE extends SSettingKey<Boolean> {
    public static final HEART_BEAT_ENABLE INSTANCE = new HEART_BEAT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public HEART_BEAT_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_push_heart_beat_package", "主播心跳包发送", bool, bool);
    }
}
