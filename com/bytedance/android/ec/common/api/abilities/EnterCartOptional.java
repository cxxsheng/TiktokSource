package com.bytedance.android.ec.common.api.abilities;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class EnterCartOptional {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EnterCartOptional) {
            return CheckNpe.checkEqual(((EnterCartOptional) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterCartOptional:%s", LIZ());
    }

    public final long getPromotionSource() {
        return this.LIZ;
    }

    public EnterCartOptional() {
        this(0L);
    }

    public EnterCartOptional(long j) {
        this.LIZ = j;
    }
}
