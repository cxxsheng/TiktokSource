package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_NEW_KTV_USE_ABR extends SettingKey<Boolean> {
    public static final LIVE_NEW_KTV_USE_ABR INSTANCE = new LIVE_NEW_KTV_USE_ABR();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_NEW_KTV_USE_ABR() {
        Boolean bool = Boolean.TRUE;
        super("LIVE_NEW_KTV_USE_ABR", "新mv开启码率自适应开关", bool, bool);
    }
}
