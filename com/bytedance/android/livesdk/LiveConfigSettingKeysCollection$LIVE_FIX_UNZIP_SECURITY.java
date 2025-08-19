package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes25.dex */
public final class LiveConfigSettingKeysCollection$LIVE_FIX_UNZIP_SECURITY extends SSettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_FIX_UNZIP_SECURITY INSTANCE = new LiveConfigSettingKeysCollection$LIVE_FIX_UNZIP_SECURITY();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_FIX_UNZIP_SECURITY() {
        Boolean bool = Boolean.TRUE;
        super("live_fix_unzip_security", "修复unzip路径穿透问题", bool, bool);
    }
}
