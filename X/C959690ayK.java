package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959690ayK {

    @SerializedName("order_ws_enable")
    public final int LIZ;

    @SerializedName("order_ws_frequency")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959690ayK) {
            return CheckNpe.checkEqual(((C959690ayK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyOrderServiceConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C959690ayK() {
        this(0, 10000);
    }

    public C959690ayK(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
