package com.bytedance.android.ec.model.event;

/* loaded from: classes53.dex */
public final class FeedAddShopCartSuccessEvent {
    public final int LIZ;
    public final boolean LIZIZ;

    public final int getCount() {
        return this.LIZ;
    }

    public final boolean isDelayChange() {
        return this.LIZIZ;
    }

    public FeedAddShopCartSuccessEvent(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
