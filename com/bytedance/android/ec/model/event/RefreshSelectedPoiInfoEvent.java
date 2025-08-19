package com.bytedance.android.ec.model.event;

import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;

/* loaded from: classes53.dex */
public final class RefreshSelectedPoiInfoEvent {
    public final ProductSelectPoiInfo poiInfo;

    public final ProductSelectPoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public RefreshSelectedPoiInfoEvent(ProductSelectPoiInfo productSelectPoiInfo) {
        this.poiInfo = productSelectPoiInfo;
    }
}
