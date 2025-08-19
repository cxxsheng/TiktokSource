package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes.dex */
public final class ENTER_ROOM_REPORT_DOULBE_CHECK extends SettingKey<Boolean> {
    public static final ENTER_ROOM_REPORT_DOULBE_CHECK INSTANCE = new ENTER_ROOM_REPORT_DOULBE_CHECK();

    /* JADX WARN: Illegal instructions before constructor call */
    public ENTER_ROOM_REPORT_DOULBE_CHECK() {
        Boolean bool = Boolean.TRUE;
        super("enter_room_report_doulbe_check", "KTV进房监控校验是否已经上报", bool, bool);
    }
}
