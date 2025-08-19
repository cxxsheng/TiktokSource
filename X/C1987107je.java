package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07je, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1987107je {

    @SerializedName("peak_loudness")
    public double LIZ;

    @SerializedName("avg_loudness")
    public double LIZIZ;

    @SerializedName("target_loudness")
    public double LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1987107je) {
            return CheckNpe.checkEqual(((C1987107je) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoudnessInfo:%s,%s,%s", LIZ());
    }

    public C1987107je() {
        this(0.0d, 0.0d, 0.0d);
    }

    public C1987107je(double d, double d2, double d3) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = d3;
    }
}
