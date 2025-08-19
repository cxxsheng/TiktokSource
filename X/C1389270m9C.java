package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0m9C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389270m9C {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("value")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1389270m9C) {
            return CheckNpe.checkEqual(((C1389270m9C) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaymentTrailTimeThreshold:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1389270m9C() {
        this(0, 0);
    }

    public C1389270m9C(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
