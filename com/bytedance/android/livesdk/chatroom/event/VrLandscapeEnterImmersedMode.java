package com.bytedance.android.livesdk.chatroom.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class VrLandscapeEnterImmersedMode {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VrLandscapeEnterImmersedMode) {
            return CheckNpe.checkEqual(((VrLandscapeEnterImmersedMode) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VrLandscapeEnterImmersedMode:%s", LIZ());
    }

    public final boolean isHide() {
        return this.LIZ;
    }

    public VrLandscapeEnterImmersedMode(boolean z) {
        this.LIZ = z;
    }
}
