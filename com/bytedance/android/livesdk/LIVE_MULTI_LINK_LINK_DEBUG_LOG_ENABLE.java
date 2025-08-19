package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_MULTI_LINK_LINK_DEBUG_LOG_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_MULTI_LINK_LINK_DEBUG_LOG_ENABLE INSTANCE = new LIVE_MULTI_LINK_LINK_DEBUG_LOG_ENABLE();

    public LIVE_MULTI_LINK_LINK_DEBUG_LOG_ENABLE() {
        super("live_multi_link_link_debug_log_enable", "多人场景连麦debug log 打印开关", Boolean.FALSE, Boolean.TRUE);
    }
}
