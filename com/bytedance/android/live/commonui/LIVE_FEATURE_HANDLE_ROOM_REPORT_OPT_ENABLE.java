package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes16.dex */
public final class LIVE_FEATURE_HANDLE_ROOM_REPORT_OPT_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_FEATURE_HANDLE_ROOM_REPORT_OPT_ENABLE INSTANCE = new LIVE_FEATURE_HANDLE_ROOM_REPORT_OPT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_FEATURE_HANDLE_ROOM_REPORT_OPT_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_feature_handle_room_report_opt_enable", "直播特征handle room上报优化", bool, bool);
    }
}
