package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes27.dex */
public final class ENABLE_LINK_PLUGIN_PRE_LOAD extends SettingKey<Integer> {
    public static final ENABLE_LINK_PLUGIN_PRE_LOAD INSTANCE = new ENABLE_LINK_PLUGIN_PRE_LOAD();

    public ENABLE_LINK_PLUGIN_PRE_LOAD() {
        super("enable_link_plugin_pre_load", "是否开启插件预加载", 0, 0, "0:默认关", "1:开启", "2:关闭");
    }
}
