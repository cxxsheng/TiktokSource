package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_USERCENTER_CHANGE_ACCOUNT_TRACE_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_USERCENTER_CHANGE_ACCOUNT_TRACE_ENABLE INSTANCE = new LIVE_USERCENTER_CHANGE_ACCOUNT_TRACE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_USERCENTER_CHANGE_ACCOUNT_TRACE_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_usercenter_change_account_trace_enable", "UserCenter账号切换更新currentUser时增加trace", bool, bool);
    }
}
