package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02DU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02DU {

    @SerializedName("monitor")
    public final int LIZ;

    @SerializedName("warning")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02DU) {
            return CheckNpe.checkEqual(((C02DU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Sample:%s,%s", LIZ());
    }

    public C02DU() {
        this(10000000, 10000);
    }

    public C02DU(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
