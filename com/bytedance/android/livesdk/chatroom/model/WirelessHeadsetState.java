package com.bytedance.android.livesdk.chatroom.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class WirelessHeadsetState {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WirelessHeadsetState) {
            return CheckNpe.checkEqual(((WirelessHeadsetState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WirelessHeadsetState:%s", LIZ());
    }

    public final boolean getWirelessHeadsetState() {
        return this.LIZ;
    }

    public WirelessHeadsetState(boolean z) {
        this.LIZ = z;
    }
}
