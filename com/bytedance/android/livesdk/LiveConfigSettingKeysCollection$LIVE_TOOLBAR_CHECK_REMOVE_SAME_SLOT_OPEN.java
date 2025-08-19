package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes27.dex */
public final class LiveConfigSettingKeysCollection$LIVE_TOOLBAR_CHECK_REMOVE_SAME_SLOT_OPEN extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_TOOLBAR_CHECK_REMOVE_SAME_SLOT_OPEN INSTANCE = new LiveConfigSettingKeysCollection$LIVE_TOOLBAR_CHECK_REMOVE_SAME_SLOT_OPEN();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_TOOLBAR_CHECK_REMOVE_SAME_SLOT_OPEN() {
        Boolean bool = Boolean.FALSE;
        super("live_toolbar_check_remove_same_slot_open", "toolbar检查时移除同槽位delay操作", bool, bool);
    }
}
