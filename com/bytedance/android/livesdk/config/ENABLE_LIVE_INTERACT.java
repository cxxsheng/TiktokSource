package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class ENABLE_LIVE_INTERACT extends SSettingKey<Boolean> {
    public static final ENABLE_LIVE_INTERACT INSTANCE = new ENABLE_LIVE_INTERACT();

    /* JADX WARN: Illegal instructions before constructor call */
    public ENABLE_LIVE_INTERACT() {
        Boolean bool = Boolean.TRUE;
        super("enable_live_interact", "是否打开视频连麦功能", bool, bool);
    }
}
