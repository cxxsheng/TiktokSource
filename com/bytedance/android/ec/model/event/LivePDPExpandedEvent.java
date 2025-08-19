package com.bytedance.android.ec.model.event;

/* loaded from: classes53.dex */
public final class LivePDPExpandedEvent {
    public final boolean LIZ;

    public final boolean isExpanded() {
        return this.LIZ;
    }

    public LivePDPExpandedEvent() {
        this(false);
    }

    public LivePDPExpandedEvent(boolean z) {
        this.LIZ = z;
    }
}
