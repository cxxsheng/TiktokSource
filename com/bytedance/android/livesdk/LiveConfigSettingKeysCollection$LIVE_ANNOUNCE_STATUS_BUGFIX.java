package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes.dex */
public final class LiveConfigSettingKeysCollection$LIVE_ANNOUNCE_STATUS_BUGFIX extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_ANNOUNCE_STATUS_BUGFIX INSTANCE = new LiveConfigSettingKeysCollection$LIVE_ANNOUNCE_STATUS_BUGFIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_ANNOUNCE_STATUS_BUGFIX() {
        Boolean bool = Boolean.TRUE;
        super("live_announce_status_bugfix", "解决预告状态信息没有正确展示的bug", bool, bool);
    }
}
