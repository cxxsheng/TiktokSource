package com.bytedance.android.livesdk.config;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class LIVE_LINKMIC_PLAY_STATUS_NAME extends SSettingKey<Map<String, ? extends Map<String, ? extends String>>> {
    public static final LIVE_LINKMIC_PLAY_STATUS_NAME INSTANCE = new LIVE_LINKMIC_PLAY_STATUS_NAME();

    public LIVE_LINKMIC_PLAY_STATUS_NAME() {
        super("live_linkmic_play_status_name", "多人场景竞争玩法高峰期管控-文案", new LinkedHashMap(), new LinkedHashMap());
    }
}
