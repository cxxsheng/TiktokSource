package com.bytedance.android.ec.adapter.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECUnFollowPair {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECUnFollowPair) {
            return CheckNpe.checkEqual(((ECUnFollowPair) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECUnFollowPair:%s,%s", LIZ());
    }

    public ECUnFollowPair(int i, String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = i;
        this.LIZIZ = roomId;
    }
}
