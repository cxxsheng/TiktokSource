package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958560awV {

    @SerializedName("Latitude")
    public final double LIZ;

    @SerializedName("Longitude")
    public final double LIZIZ;

    @SerializedName("Timestamp")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958560awV) {
            return CheckNpe.checkEqual(((C958560awV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GPS:%s,%s,%s", LIZ());
    }

    public C958560awV(double d, double d2, int i) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = i;
    }
}
