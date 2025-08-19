package com.bytedance.android.livesdk.event;

import X.C1528505rs;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class BarrageCleanScreenEvent extends C1528505rs {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BarrageCleanScreenEvent) {
            return CheckNpe.checkEqual(((BarrageCleanScreenEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BarrageCleanScreenEvent:%s", LIZ());
    }

    public final boolean isClear() {
        return this.LIZ;
    }

    public BarrageCleanScreenEvent(boolean z) {
        this.LIZ = z;
    }
}
