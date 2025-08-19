package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_BLOCK_REAL_NAME_VERIFY_JSB_CALLBACK extends SettingKey<Boolean> {
    public static final LIVE_BLOCK_REAL_NAME_VERIFY_JSB_CALLBACK INSTANCE = new LIVE_BLOCK_REAL_NAME_VERIFY_JSB_CALLBACK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BLOCK_REAL_NAME_VERIFY_JSB_CALLBACK() {
        Boolean bool = Boolean.TRUE;
        super("live_block_real_name_verify_jsb_callback", "多人场景实名认证时屏蔽JSB老接口回调", bool, bool);
    }
}
