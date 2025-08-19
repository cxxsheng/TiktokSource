package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.MultiLinkGiftImproveConfig;
import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes52.dex */
public final class LIVE_MULTI_LINK_GIFT_IMPROVE extends SSettingKey<MultiLinkGiftImproveConfig> {
    public static final LIVE_MULTI_LINK_GIFT_IMPROVE INSTANCE = new LIVE_MULTI_LINK_GIFT_IMPROVE();

    public LIVE_MULTI_LINK_GIFT_IMPROVE() {
        super("live_multi_link_gift_improve", "多人动效渲染升级配置", new MultiLinkGiftImproveConfig(), new MultiLinkGiftImproveConfig());
    }
}
