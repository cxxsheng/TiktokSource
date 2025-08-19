package com.bytedance.android.ec.live.api.commerce.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHideAllLiveDialogFragmentEvent {
    public final String LIZ;

    public final String getRoomId() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECHideAllLiveDialogFragmentEvent:%s", this.LIZ);
    }

    public ECHideAllLiveDialogFragmentEvent(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = roomId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECHideAllLiveDialogFragmentEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ECHideAllLiveDialogFragmentEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
