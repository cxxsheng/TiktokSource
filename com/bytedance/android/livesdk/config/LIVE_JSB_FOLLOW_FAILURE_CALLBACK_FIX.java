package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_JSB_FOLLOW_FAILURE_CALLBACK_FIX extends SettingKey<Boolean> {
    public static final LIVE_JSB_FOLLOW_FAILURE_CALLBACK_FIX INSTANCE = new LIVE_JSB_FOLLOW_FAILURE_CALLBACK_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_JSB_FOLLOW_FAILURE_CALLBACK_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_jsb_follow_failure_callback_fix", "关注主播jsb请求失败走finishWithFailure", bool, bool);
    }
}
