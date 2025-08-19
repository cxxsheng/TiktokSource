package com.bytedance.android.livesdk.config;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class LINK_MONITOR_EVNET_BLACK_LIST extends SSettingKey<List<? extends String>> {
    public static final LINK_MONITOR_EVNET_BLACK_LIST INSTANCE = new LINK_MONITOR_EVNET_BLACK_LIST();

    public LINK_MONITOR_EVNET_BLACK_LIST() {
        super("link_monitor_event_black_list", "连麦端监控上报黑名单，用于屏蔽观众端误报", new ArrayList(), new ArrayList());
    }
}
