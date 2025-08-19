package com.bytedance.android.livesdk.chatroom.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class LiveAnchorAudioFocusGetEvent {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveAnchorAudioFocusGetEvent) {
            return CheckNpe.checkEqual(((LiveAnchorAudioFocusGetEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveAnchorAudioFocusGetEvent:%s", LIZ());
    }

    public final boolean getGet() {
        return this.LIZ;
    }

    public LiveAnchorAudioFocusGetEvent(boolean z) {
        this.LIZ = z;
    }
}
