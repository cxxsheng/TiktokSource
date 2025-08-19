package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_LINK_SECURITY_CHECK_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_LINK_SECURITY_CHECK_ENABLE INSTANCE = new LIVE_LINK_SECURITY_CHECK_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINK_SECURITY_CHECK_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_link_security_check_enable", "多人场景音视频在线检测开关", bool, bool);
    }
}
