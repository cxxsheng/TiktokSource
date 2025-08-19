package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class LIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_CONFIG extends SettingKey<Map<String, ? extends String>> {
    public static final LIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_CONFIG INSTANCE = new LIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_CONFIG();

    public LIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_CONFIG() {
        super("live_linkmic_leave_page_v2_config", "多人连线结束页样式配置", new LinkedHashMap(), new LinkedHashMap());
    }
}
