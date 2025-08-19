package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LiveConfigSettingKeysCollection$LIVE_STREAM_ENABLE_SEI_SIGN extends SSettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_STREAM_ENABLE_SEI_SIGN INSTANCE = new LiveConfigSettingKeysCollection$LIVE_STREAM_ENABLE_SEI_SIGN();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_STREAM_ENABLE_SEI_SIGN() {
        Boolean bool = Boolean.TRUE;
        super("live_stream_enable_sei_sign", "是否启用SEI帧签名", bool, bool);
    }
}
