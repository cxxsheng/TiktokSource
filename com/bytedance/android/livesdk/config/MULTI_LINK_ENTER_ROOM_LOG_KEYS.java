package com.bytedance.android.livesdk.config;

import X.C669050Q6a;
import com.bytedance.android.live.core.setting.SettingKey;
import java.util.List;

/* loaded from: classes8.dex */
public final class MULTI_LINK_ENTER_ROOM_LOG_KEYS extends SettingKey<List<? extends String>> {
    public static final MULTI_LINK_ENTER_ROOM_LOG_KEYS INSTANCE = new MULTI_LINK_ENTER_ROOM_LOG_KEYS();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_LINK_ENTER_ROOM_LOG_KEYS() {
        List<String> list = C669050Q6a.LIZ;
        super("multi_link_enter_room_log_keys", "多人场景进房埋点上报链路细节耗时keys集合", list, list);
    }
}
