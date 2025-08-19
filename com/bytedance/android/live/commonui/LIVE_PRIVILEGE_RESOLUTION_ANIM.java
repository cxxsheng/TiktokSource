package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.PrivilegeResolutionAnimConfig;

/* loaded from: classes16.dex */
public final class LIVE_PRIVILEGE_RESOLUTION_ANIM extends SettingKey<PrivilegeResolutionAnimConfig> {
    public static final LIVE_PRIVILEGE_RESOLUTION_ANIM INSTANCE = new LIVE_PRIVILEGE_RESOLUTION_ANIM();

    public LIVE_PRIVILEGE_RESOLUTION_ANIM() {
        super("live_privilege_resolution_anime", "权益清晰度切换动画", new PrivilegeResolutionAnimConfig(), new PrivilegeResolutionAnimConfig());
    }
}
