package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_MULTILINK_MODULAR_OPEN_SETTING extends SettingKey<MultiLinkModularOpenSetting> {
    public static final LIVE_MULTILINK_MODULAR_OPEN_SETTING INSTANCE = new LIVE_MULTILINK_MODULAR_OPEN_SETTING();

    public LIVE_MULTILINK_MODULAR_OPEN_SETTING() {
        super("live_multilink_modular_open_setting", "多人场景模块化开关配置", new MultiLinkModularOpenSetting(), new MultiLinkModularOpenSetting());
    }
}
