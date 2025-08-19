package com.bytedance.android.ec.core.hybrid.events;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECStoreHeightChangeEvent {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECStoreHeightChangeEvent) {
            return CheckNpe.checkEqual(((ECStoreHeightChangeEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECStoreHeightChangeEvent:%s,%s", LIZ());
    }

    public final int getHeight() {
        return this.LIZ;
    }

    public final String getTargetContainer() {
        return this.LIZIZ;
    }

    public ECStoreHeightChangeEvent(int i, String targetContainer) {
        Intrinsics.checkNotNullParameter(targetContainer, "targetContainer");
        this.LIZ = i;
        this.LIZIZ = targetContainer;
    }
}
