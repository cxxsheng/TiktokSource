package com.bytedance.android.livesdk.chatroom.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VSCameraChangeEvent {
    public final VSJumpCameraEvent LIZ;
    public final VSJumpCameraEvent LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VSCameraChangeEvent) {
            return CheckNpe.checkEqual(((VSCameraChangeEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VSCameraChangeEvent:%s,%s", LIZ());
    }

    public final VSJumpCameraEvent getFrom() {
        return this.LIZ;
    }

    public final VSJumpCameraEvent getTo() {
        return this.LIZIZ;
    }

    public VSCameraChangeEvent(VSJumpCameraEvent from, VSJumpCameraEvent to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.LIZ = from;
        this.LIZIZ = to;
    }
}
