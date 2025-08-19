package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1990707kE {

    @SerializedName("holder_cost_rate")
    public final double LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Double.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1990707kE) {
            return CheckNpe.checkEqual(((C1990707kE) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileReportRateConfig:%s", LIZIZ());
    }

    public final double LIZ() {
        return this.LIZ;
    }

    public C1990707kE() {
        this(0.0d);
    }

    public C1990707kE(double d) {
        this.LIZ = d;
    }
}
