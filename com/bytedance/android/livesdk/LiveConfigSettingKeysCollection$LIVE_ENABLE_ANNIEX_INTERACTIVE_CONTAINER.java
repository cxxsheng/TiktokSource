package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class LiveConfigSettingKeysCollection$LIVE_ENABLE_ANNIEX_INTERACTIVE_CONTAINER extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_ENABLE_ANNIEX_INTERACTIVE_CONTAINER INSTANCE = new LiveConfigSettingKeysCollection$LIVE_ENABLE_ANNIEX_INTERACTIVE_CONTAINER();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_ENABLE_ANNIEX_INTERACTIVE_CONTAINER() {
        Boolean bool = Boolean.TRUE;
        super("enable_annieX_interactive_container", "是否启用互动组件使用annieX容器", bool, bool);
    }
}
