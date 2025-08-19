package com.bytedance.android.ec.core.hybrid.events;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CloseBulletBottomDialogEvent {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseBulletBottomDialogEvent:%s", this.LIZ);
    }

    public CloseBulletBottomDialogEvent(String containerID) {
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        this.LIZ = containerID;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloseBulletBottomDialogEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((CloseBulletBottomDialogEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
