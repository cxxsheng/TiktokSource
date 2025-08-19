package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_LINK_FOLLOW_GUIDE extends SSettingKey<Boolean> {
    public static final LIVE_LINK_FOLLOW_GUIDE INSTANCE = new LIVE_LINK_FOLLOW_GUIDE();

    public LIVE_LINK_FOLLOW_GUIDE() {
        super("live_link_follow_guide", "连线用户是否开启互关引导", Boolean.FALSE, Boolean.TRUE);
    }
}
