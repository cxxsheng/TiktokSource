package com.bytedance.android.bcm.api.util;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes7.dex */
public final class BcmExtKt {
    public static final BtmItemBuilder setDescription(BtmItemBuilder btmItemBuilder, BcmParams bcmParams) {
        btmItemBuilder.internalSetUnitParams(MiPushMessage.KEY_DESC, bcmParams);
        return btmItemBuilder;
    }

    public static final BtmItemBuilder setUnitParams(BtmItemBuilder btmItemBuilder, String str, BcmParams bcmParams) {
        btmItemBuilder.internalSetUnitParams(str, bcmParams);
        return btmItemBuilder;
    }
}
