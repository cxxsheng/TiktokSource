package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_LINK_SECURITY_CHECK_ONLINE_LIST extends SSettingKey<Boolean> {
    public static final LIVE_LINK_SECURITY_CHECK_ONLINE_LIST INSTANCE = new LIVE_LINK_SECURITY_CHECK_ONLINE_LIST();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINK_SECURITY_CHECK_ONLINE_LIST() {
        Boolean bool = Boolean.TRUE;
        super("live_link_security_check_online_list", "多人场景音视频在线检测-检测用户列表状态", bool, bool);
    }
}
