package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes25.dex */
public final class TOOLBAR_ADD_MSG_FILTER_LOGIC extends SettingKey<Boolean> {
    public static final TOOLBAR_ADD_MSG_FILTER_LOGIC INSTANCE = new TOOLBAR_ADD_MSG_FILTER_LOGIC();

    /* JADX WARN: Illegal instructions before constructor call */
    public TOOLBAR_ADD_MSG_FILTER_LOGIC() {
        Boolean bool = Boolean.TRUE;
        super("toolbar_add_msg_filter_logic", "公共槽位msg前置过滤", bool, bool);
    }
}
