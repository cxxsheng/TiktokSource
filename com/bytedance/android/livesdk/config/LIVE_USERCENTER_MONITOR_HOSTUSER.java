package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_USERCENTER_MONITOR_HOSTUSER extends SettingKey<Boolean> {
    public static final LIVE_USERCENTER_MONITOR_HOSTUSER INSTANCE = new LIVE_USERCENTER_MONITOR_HOSTUSER();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_USERCENTER_MONITOR_HOSTUSER() {
        Boolean bool = Boolean.TRUE;
        super("live_usercenter_monitor_hostuser", "是否监控UserCenter hostUser为null", bool, bool);
    }
}
