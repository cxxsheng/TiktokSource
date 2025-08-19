package com.bytedance.android.livesdk.chatroom.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveProfileDialogDismissEvent {
    public final String LIZ;

    public final String getUserId() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveProfileDialogDismissEvent:%s", this.LIZ);
    }

    public LiveProfileDialogDismissEvent(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = userId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveProfileDialogDismissEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((LiveProfileDialogDismissEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
