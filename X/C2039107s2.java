package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07s2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2039107s2 {

    @SerializedName("rp_detail_status")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2039107s2) {
            return CheckNpe.checkEqual(((C2039107s2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RpDetail:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2039107s2() {
        this(-1);
    }

    public C2039107s2(int i) {
        this.LIZ = i;
    }
}
