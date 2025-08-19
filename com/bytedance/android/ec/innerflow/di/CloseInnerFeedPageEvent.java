package com.bytedance.android.ec.innerflow.di;

/* loaded from: classes53.dex */
public final class CloseInnerFeedPageEvent {
    public final boolean LIZ;

    public final boolean getFeedTabPause() {
        return this.LIZ;
    }

    public CloseInnerFeedPageEvent() {
        this(false);
    }

    public CloseInnerFeedPageEvent(boolean z) {
        this.LIZ = z;
    }
}
