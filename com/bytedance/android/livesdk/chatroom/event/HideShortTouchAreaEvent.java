package com.bytedance.android.livesdk.chatroom.event;

import X.C1528505rs;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class HideShortTouchAreaEvent extends C1528505rs {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HideShortTouchAreaEvent) {
            return CheckNpe.checkEqual(((HideShortTouchAreaEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HideShortTouchAreaEvent:%s", LIZ());
    }

    public final boolean getShouldHideShortTouchAreaEvent() {
        return this.LIZ;
    }

    public HideShortTouchAreaEvent(boolean z) {
        this.LIZ = z;
    }
}
