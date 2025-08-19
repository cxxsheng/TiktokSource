package com.bytedance.android.livesdk.chatroom.ui;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class PaidInfo {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PaidInfo) {
            return CheckNpe.checkEqual(((PaidInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaidInfo:%s", LIZ());
    }

    public final boolean isPaid() {
        return this.LIZ;
    }

    public PaidInfo(boolean z) {
        this.LIZ = z;
    }
}
