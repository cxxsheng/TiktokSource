package com.bytedance.android.ec.live.api.commerce.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ECShowBubbleEvent {
    public final boolean LIZ = false;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECShowBubbleEvent) {
            return CheckNpe.checkEqual(((ECShowBubbleEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECShowBubbleEvent:%s", LIZ());
    }

    public final boolean getShow() {
        return this.LIZ;
    }
}
