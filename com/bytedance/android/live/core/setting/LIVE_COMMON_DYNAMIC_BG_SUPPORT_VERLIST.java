package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes.dex */
public final class LIVE_COMMON_DYNAMIC_BG_SUPPORT_VERLIST extends SSettingKey<Integer[]> {
    public static final LIVE_COMMON_DYNAMIC_BG_SUPPORT_VERLIST INSTANCE = new LIVE_COMMON_DYNAMIC_BG_SUPPORT_VERLIST();

    public LIVE_COMMON_DYNAMIC_BG_SUPPORT_VERLIST() {
        super("live_common_dynamic_bg_support_verlist", "通用麦位支持动态切割的ver", new Integer[]{16}, new Integer[]{16});
    }
}
