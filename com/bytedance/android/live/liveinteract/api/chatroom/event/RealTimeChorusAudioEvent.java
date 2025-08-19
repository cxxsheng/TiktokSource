package com.bytedance.android.live.liveinteract.api.chatroom.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes52.dex */
public final class RealTimeChorusAudioEvent {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RealTimeChorusAudioEvent) {
            return CheckNpe.checkEqual(((RealTimeChorusAudioEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RealTimeChorusAudioEvent:%s", LIZ());
    }

    public final boolean getInRealTimeChorus() {
        return this.LIZ;
    }

    public RealTimeChorusAudioEvent(boolean z) {
        this.LIZ = z;
    }
}
