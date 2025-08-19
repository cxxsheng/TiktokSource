package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07s0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2038907s0 {

    @SerializedName("launch_require_min_network_level")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2038907s0) {
            return CheckNpe.checkEqual(((C2038907s0) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetworkLevelConfig:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C2038907s0() {
        this(5);
    }

    public C2038907s0(int i) {
        this.LIZ = i;
    }
}
