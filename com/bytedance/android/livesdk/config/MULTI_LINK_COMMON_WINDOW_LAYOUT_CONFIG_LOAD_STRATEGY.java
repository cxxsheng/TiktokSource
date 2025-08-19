package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class MULTI_LINK_COMMON_WINDOW_LAYOUT_CONFIG_LOAD_STRATEGY extends SSettingKey<MultiLinkLayoutConfigLoadStrategy> {
    public static final MULTI_LINK_COMMON_WINDOW_LAYOUT_CONFIG_LOAD_STRATEGY INSTANCE = new MULTI_LINK_COMMON_WINDOW_LAYOUT_CONFIG_LOAD_STRATEGY();

    public MULTI_LINK_COMMON_WINDOW_LAYOUT_CONFIG_LOAD_STRATEGY() {
        super("multi_link_common_window_layout_config_load_strategy", "通用布局配置化参数加载策略", new MultiLinkLayoutConfigLoadStrategy(), new MultiLinkLayoutConfigLoadStrategy());
    }
}
