package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_MULTI_LINK_PLUGIN_CHECKER_HOST_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_MULTI_LINK_PLUGIN_CHECKER_HOST_ENABLE INSTANCE = new LIVE_MULTI_LINK_PLUGIN_CHECKER_HOST_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MULTI_LINK_PLUGIN_CHECKER_HOST_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_multi_link_plugin_checker_host_enable", "多人场景连麦插件检测宿主是否支持连麦插件头条 lite 等宿主屏蔽", bool, bool);
    }
}
