package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07oF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2015607oF {

    @SerializedName("location_time_opt")
    public final boolean LIZ;

    @SerializedName("location_distance_threshold")
    public final double LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2015607oF) {
            return CheckNpe.checkEqual(((C2015607oF) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GrouponLocationOptConfig:%s,%s", LIZJ());
    }

    public final double LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C2015607oF() {
        this(false, 0.0d);
    }

    public C2015607oF(boolean z, double d) {
        this.LIZ = z;
        this.LIZIZ = d;
    }
}
