package com.bytedance.android.livesdk.ktvapi;

import com.bytedance.android.livesdk.message.model.IOrderInfo;

/* loaded from: classes52.dex */
public final class KtvSingerChangedEvent {
    public final IOrderInfo LIZ;

    public final IOrderInfo getOrderInfo() {
        return this.LIZ;
    }

    public KtvSingerChangedEvent(IOrderInfo iOrderInfo) {
        this.LIZ = iOrderInfo;
    }
}
