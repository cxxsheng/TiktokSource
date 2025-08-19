package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.KtvAvatarResourceConfig;
import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_KTV_AVATAR_RESOURCE_CONFIG extends SSettingKey<KtvAvatarResourceConfig> {
    public static final LIVE_KTV_AVATAR_RESOURCE_CONFIG INSTANCE = new LIVE_KTV_AVATAR_RESOURCE_CONFIG();

    public LIVE_KTV_AVATAR_RESOURCE_CONFIG() {
        super("live_multi_ktv_avatar_resources", "ktv avatar数字人相关的资源配置", new KtvAvatarResourceConfig(), new KtvAvatarResourceConfig());
    }
}
