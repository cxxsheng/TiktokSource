package com.bytedance.android.livesdk.chatroom.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class LiveAnchorAccessibilityOnEvent {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveAnchorAccessibilityOnEvent) {
            return CheckNpe.checkEqual(((LiveAnchorAccessibilityOnEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveAnchorAccessibilityOnEvent:%s", LIZ());
    }

    public final boolean getOn() {
        return this.LIZ;
    }

    public LiveAnchorAccessibilityOnEvent(boolean z) {
        this.LIZ = z;
    }
}
