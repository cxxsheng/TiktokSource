package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class LiveConfigSettingKeysCollection$LIVE_BAN_USER_CARD_ENABLE extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_BAN_USER_CARD_ENABLE INSTANCE = new LiveConfigSettingKeysCollection$LIVE_BAN_USER_CARD_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_BAN_USER_CARD_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_ban_user_card_enable", "是否开启禁止打开用户个人卡片", bool, bool);
    }
}
