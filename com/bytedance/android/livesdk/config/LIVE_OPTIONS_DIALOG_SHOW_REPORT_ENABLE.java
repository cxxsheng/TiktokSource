package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_OPTIONS_DIALOG_SHOW_REPORT_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_OPTIONS_DIALOG_SHOW_REPORT_ENABLE INSTANCE = new LIVE_OPTIONS_DIALOG_SHOW_REPORT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_OPTIONS_DIALOG_SHOW_REPORT_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_option_dialog_show_report", "直播间长按中的举报选项开关", bool, bool, "true:开启", "false:关闭");
    }
}
