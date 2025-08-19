package com.bytedance.android.ad.sdk.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class AdImageInfo {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AdImageInfo) {
            return CheckNpe.checkEqual(((AdImageInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdImageInfo:%s,%s", LIZ());
    }

    public AdImageInfo() {
        this(0, 0);
    }

    public AdImageInfo(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
