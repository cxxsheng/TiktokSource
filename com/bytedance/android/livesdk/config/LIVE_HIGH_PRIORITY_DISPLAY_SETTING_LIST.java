package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_HIGH_PRIORITY_DISPLAY_SETTING_LIST extends SSettingKey<String> {
    public static final LIVE_HIGH_PRIORITY_DISPLAY_SETTING_LIST INSTANCE = new LIVE_HIGH_PRIORITY_DISPLAY_SETTING_LIST();

    public LIVE_HIGH_PRIORITY_DISPLAY_SETTING_LIST() {
        super("live_high_priority_display_setting_list", "为方便自动化测试置顶的setting选项", "[\n                \"live_host_ws_message_push_enable\",\n                \"live_open_platform_host_ws_message_push_enable\",\n                \"live_open_platform_ws_message_push_enable\",\n                \"live_ws_message_connect_strategy\",\n                \"live_ws_message_push_enable\",\n]", "[\n                \"live_host_ws_message_push_enable\",\n                \"live_open_platform_host_ws_message_push_enable\",\n                \"live_open_platform_ws_message_push_enable\",\n                \"live_ws_message_connect_strategy\",\n                \"live_ws_message_push_enable\",\n]", false);
    }
}
