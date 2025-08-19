package com.bytedance.android.livesdk.chatroom.event;

import X.C1528505rs;

/* loaded from: classes34.dex */
public final class AnchorSilenceEvent extends C1528505rs {
    public final boolean LIZ;

    public final boolean isSilence() {
        return this.LIZ;
    }

    public AnchorSilenceEvent() {
        this(false);
    }

    public AnchorSilenceEvent(boolean z) {
        this.LIZ = z;
    }
}
