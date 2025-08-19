package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.model.PKSimpleAtmosphereAnimationUrl;

/* loaded from: classes52.dex */
public final class LIVE_PK_SIMPLE_ATMOSPHERE_ANIMATION_URLS extends SSettingKey<PKSimpleAtmosphereAnimationUrl> {
    public static final LIVE_PK_SIMPLE_ATMOSPHERE_ANIMATION_URLS INSTANCE = new LIVE_PK_SIMPLE_ATMOSPHERE_ANIMATION_URLS();

    public LIVE_PK_SIMPLE_ATMOSPHERE_ANIMATION_URLS() {
        super("live_pk_simple_atmosphere_animation_urls_v2", "pk运营氛围的一大堆动画url,pk降噪进行表情合并", new PKSimpleAtmosphereAnimationUrl(), new PKSimpleAtmosphereAnimationUrl());
    }
}
