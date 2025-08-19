package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class REVLINK_PRELOAD_WIDGET_ENABLE extends SSettingKey<Boolean> {
    public static final REVLINK_PRELOAD_WIDGET_ENABLE INSTANCE = new REVLINK_PRELOAD_WIDGET_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public REVLINK_PRELOAD_WIDGET_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("revlink_preload_widget_enable", "是否加载RevLinkPreloadWidget", bool, bool);
    }
}
