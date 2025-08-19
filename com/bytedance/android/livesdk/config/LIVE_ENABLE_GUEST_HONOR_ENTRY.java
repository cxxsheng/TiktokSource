package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_ENABLE_GUEST_HONOR_ENTRY extends SettingKey<Boolean> {
    public static final LIVE_ENABLE_GUEST_HONOR_ENTRY INSTANCE = new LIVE_ENABLE_GUEST_HONOR_ENTRY();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_GUEST_HONOR_ENTRY() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_guest_honor_entry", "是否开启嘉宾荣誉入口", bool, bool);
    }
}
