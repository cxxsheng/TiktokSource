package com.bytedance.android.ec.model.event;

/* loaded from: classes7.dex */
public final class LiveShowAnchorV3Event {
    public final boolean LIZ;

    public final boolean isShowAnchorV3Fragment() {
        return this.LIZ;
    }

    public LiveShowAnchorV3Event() {
        this(false);
    }

    public LiveShowAnchorV3Event(boolean z) {
        this.LIZ = z;
    }
}
