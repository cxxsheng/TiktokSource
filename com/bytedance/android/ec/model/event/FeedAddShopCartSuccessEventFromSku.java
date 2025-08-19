package com.bytedance.android.ec.model.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FeedAddShopCartSuccessEventFromSku {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final int getCount() {
        return this.LIZ;
    }

    public final String getPromotionId() {
        return this.LIZLLL;
    }

    public final String getSkuImage() {
        return this.LIZIZ;
    }

    public final boolean isDelayChange() {
        return this.LIZJ;
    }

    public FeedAddShopCartSuccessEventFromSku(int i, String str, boolean z, String promotionId) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = promotionId;
    }
}
