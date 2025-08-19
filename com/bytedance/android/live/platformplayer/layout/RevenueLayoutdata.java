package com.bytedance.android.live.platformplayer.layout;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes16.dex */
public final class RevenueLayoutdata {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RevenueLayoutdata) {
            return CheckNpe.checkEqual(((RevenueLayoutdata) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevenueLayoutdata:%s,%s,%s,%s", LIZ());
    }

    public final boolean getHasPkBar() {
        return this.LIZ;
    }

    public final int getPkBarHeightInPx() {
        return this.LIZIZ;
    }

    public final int getTopReserveHeight() {
        return this.LIZLLL;
    }

    public final boolean getTransForTop() {
        return this.LIZJ;
    }

    public RevenueLayoutdata(boolean z, int i, boolean z2, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = i2;
    }
}
