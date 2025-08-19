package com.bytedance.android.livesdk.config;

/* loaded from: classes25.dex */
public final class ENABLE_OPEN_LYNX_CONTROL_SHOW_HIDE extends SSettingKey<Boolean> {
    public static final ENABLE_OPEN_LYNX_CONTROL_SHOW_HIDE INSTANCE = new ENABLE_OPEN_LYNX_CONTROL_SHOW_HIDE();

    /* JADX WARN: Illegal instructions before constructor call */
    public ENABLE_OPEN_LYNX_CONTROL_SHOW_HIDE() {
        Boolean bool = Boolean.TRUE;
        super("enable_ctrl_open_lynx_view_show_hide", "端上手动控制lynxview的onShow和onHide", bool, bool);
    }
}
