package com.bytedance.android.livesdk.config;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class LIVE_ACTIVITY_ENTERT_ROOM_REPORT_ACCESS_LIST extends SSettingKey<List<? extends String>> {
    public static final LIVE_ACTIVITY_ENTERT_ROOM_REPORT_ACCESS_LIST INSTANCE = new LIVE_ACTIVITY_ENTERT_ROOM_REPORT_ACCESS_LIST();

    public LIVE_ACTIVITY_ENTERT_ROOM_REPORT_ACCESS_LIST() {
        super("ttlive_activity_enter_room_report_access_list", "上报schema进房授权list", new ArrayList(), new ArrayList());
    }
}
