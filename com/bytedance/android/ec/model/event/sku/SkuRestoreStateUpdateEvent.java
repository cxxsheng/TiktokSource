package com.bytedance.android.ec.model.event.sku;

import com.bytedance.android.ec.model.sku.SkuRestoreState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuRestoreStateUpdateEvent {
    public final String LIZ;
    public final SkuRestoreState LIZIZ;
    public final String LIZJ;

    public final String getEventSessionId() {
        return this.LIZ;
    }

    public final SkuRestoreState getSkuRestoreState() {
        return this.LIZIZ;
    }

    public final String getSkuSessionId() {
        return this.LIZJ;
    }

    public SkuRestoreStateUpdateEvent(String eventSessionId, SkuRestoreState skuRestoreState, String skuSessionId) {
        Intrinsics.checkNotNullParameter(eventSessionId, "eventSessionId");
        Intrinsics.checkNotNullParameter(skuSessionId, "skuSessionId");
        this.LIZ = eventSessionId;
        this.LIZIZ = skuRestoreState;
        this.LIZJ = skuSessionId;
    }
}
