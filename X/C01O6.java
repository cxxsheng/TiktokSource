package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01O6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01O6 {

    @SerializedName("status_code")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01O6) {
            return CheckNpe.checkEqual(((C01O6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NormalIncentiveResponse:%s", LIZ());
    }

    public C01O6() {
        this(0);
    }

    public C01O6(int i) {
        this.LIZ = i;
    }
}
