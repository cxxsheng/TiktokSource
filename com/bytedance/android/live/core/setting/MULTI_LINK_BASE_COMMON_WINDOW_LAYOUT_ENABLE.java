package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class MULTI_LINK_BASE_COMMON_WINDOW_LAYOUT_ENABLE extends SSettingKey<Boolean> {
    public static final MULTI_LINK_BASE_COMMON_WINDOW_LAYOUT_ENABLE INSTANCE = new MULTI_LINK_BASE_COMMON_WINDOW_LAYOUT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_LINK_BASE_COMMON_WINDOW_LAYOUT_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("multi_link_base_common_window_layout_enable", "是否启用WindowLayout新布局", bool, bool);
    }
}
