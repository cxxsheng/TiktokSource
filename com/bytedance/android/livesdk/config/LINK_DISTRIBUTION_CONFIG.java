package com.bytedance.android.livesdk.config;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class LINK_DISTRIBUTION_CONFIG extends SSettingKey<Map<String, ? extends String>> {
    public static final LINK_DISTRIBUTION_CONFIG INSTANCE = new LINK_DISTRIBUTION_CONFIG();

    public LINK_DISTRIBUTION_CONFIG() {
        super("live_linkmic_weak_distribution_config", "连线分发状态设置面板信息", new LinkedHashMap(), new LinkedHashMap(), true);
    }
}
