package com.bytedance.android.livesdk.chatroom.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class InterAlphaEvent {
    public final float LIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InterAlphaEvent) {
            return CheckNpe.checkEqual(((InterAlphaEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InterAlphaEvent:%s", LIZ());
    }

    public final float getFactor() {
        return this.LIZ;
    }

    public InterAlphaEvent(float f) {
        this.LIZ = f;
    }
}
