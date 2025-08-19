package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1990807kF {

    @SerializedName("bind_rate")
    public final double LIZ;

    @SerializedName("preload_rate")
    public final double LIZIZ;

    @SerializedName("mem_rate")
    public final double LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1990807kF) {
            return CheckNpe.checkEqual(((C1990807kF) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BulletRateSetting:%s,%s,%s", LIZIZ());
    }

    public final double LIZ() {
        return this.LIZJ;
    }

    public C1990807kF() {
        this(0.01d, 0.001d, 0.01d);
    }

    public C1990807kF(double d, double d2, double d3) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = d3;
    }
}
