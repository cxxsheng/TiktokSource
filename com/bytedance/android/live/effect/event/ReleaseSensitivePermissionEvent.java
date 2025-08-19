package com.bytedance.android.live.effect.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ReleaseSensitivePermissionEvent {
    public final ReleaseStatus LIZ;

    public final ReleaseStatus getStatus() {
        return this.LIZ;
    }

    public ReleaseSensitivePermissionEvent(ReleaseStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
    }
}
