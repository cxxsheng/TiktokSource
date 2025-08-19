package com.bytedance.android.ec.host.api.collect;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectionChangedEvent {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CollectionChangedEvent) {
            return CheckNpe.checkEqual(((CollectionChangedEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectionChangedEvent:%s,%s", LIZ());
    }

    public CollectionChangedEvent(boolean z, String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LIZ = z;
        this.LIZIZ = itemId;
    }
}
