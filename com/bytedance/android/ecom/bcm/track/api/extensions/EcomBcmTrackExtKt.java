package com.bytedance.android.ecom.bcm.track.api.extensions;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.util.BcmExtKt;
import com.bytedance.android.btm.api.model.BtmItemBuilder;

/* loaded from: classes7.dex */
public final class EcomBcmTrackExtKt {
    public static final BtmItemBuilder setUnitEcomTrackParams(BtmItemBuilder btmItemBuilder, BcmParams bcmParams) {
        BcmExtKt.setUnitParams(btmItemBuilder, "ecom_entrance", bcmParams);
        return btmItemBuilder;
    }
}
