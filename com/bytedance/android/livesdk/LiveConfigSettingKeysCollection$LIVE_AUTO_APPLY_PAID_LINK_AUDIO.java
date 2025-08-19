package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LiveConfigSettingKeysCollection$LIVE_AUTO_APPLY_PAID_LINK_AUDIO extends SSettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_AUTO_APPLY_PAID_LINK_AUDIO INSTANCE = new LiveConfigSettingKeysCollection$LIVE_AUTO_APPLY_PAID_LINK_AUDIO();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_AUTO_APPLY_PAID_LINK_AUDIO() {
        Boolean bool = Boolean.TRUE;
        super("live_auto_apply_paid_link_audio", "付费连线强触达进房是否默认走语音", bool, bool);
    }
}
