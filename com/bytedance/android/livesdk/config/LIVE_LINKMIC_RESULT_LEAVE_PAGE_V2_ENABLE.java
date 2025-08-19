package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_ENABLE INSTANCE = new LIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_linkmic_leave_page_v2_enable", "多人连线结束页样式(0: 旧样式, 1: 新样式带嘉宾贡献榜和房间推荐)", bool, bool);
    }
}
