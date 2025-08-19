package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes25.dex */
public final class LIVE_ANCHOR_SHARE_MINI_APP_RELEASE_SENSITIVE_PERMISSION extends SettingKey<Boolean> {
    public static final LIVE_ANCHOR_SHARE_MINI_APP_RELEASE_SENSITIVE_PERMISSION INSTANCE = new LIVE_ANCHOR_SHARE_MINI_APP_RELEASE_SENSITIVE_PERMISSION();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ANCHOR_SHARE_MINI_APP_RELEASE_SENSITIVE_PERMISSION() {
        Boolean bool = Boolean.TRUE;
        super("ttlive_anchor_share_mini_app_release_sensitive_permission", "直播分享小程序时释放合规权限", bool, bool);
    }
}
