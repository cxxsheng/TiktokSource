package com.bytedance.android.livesdk.chatroom.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ShowPayCancelChargePanelEvent {
    public final String LIZ;
    public final String LIZIZ;

    public final String getGs() {
        return this.LIZIZ;
    }

    public final String getOrderId() {
        return this.LIZ;
    }

    public ShowPayCancelChargePanelEvent(String orderId, String gs) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(gs, "gs");
        this.LIZ = orderId;
        this.LIZIZ = gs;
    }
}
