package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01OY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OY {

    @SerializedName("now")
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01OY) {
            return CheckNpe.checkEqual(((C01OY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Extra:%s", LIZ());
    }

    public C01OY(long j) {
        this.LIZ = j;
    }
}
