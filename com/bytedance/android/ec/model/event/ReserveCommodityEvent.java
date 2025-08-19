package com.bytedance.android.ec.model.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ReserveCommodityEvent {
    public final String commodityId;

    public final String getCommodityId() {
        return this.commodityId;
    }

    public ReserveCommodityEvent(String commodityId) {
        Intrinsics.checkNotNullParameter(commodityId, "commodityId");
        this.commodityId = commodityId;
    }
}
