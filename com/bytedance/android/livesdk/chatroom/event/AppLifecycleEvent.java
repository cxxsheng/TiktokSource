package com.bytedance.android.livesdk.chatroom.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class AppLifecycleEvent {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppLifecycleEvent) {
            return CheckNpe.checkEqual(((AppLifecycleEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppLifecycleEvent:%s", LIZ());
    }

    public final int getState() {
        return this.LIZ;
    }

    public AppLifecycleEvent(int i) {
        this.LIZ = i;
    }
}
