package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2051207tz {

    @SerializedName("vivo_remove_total_switch")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2051207tz) {
            return CheckNpe.checkEqual(((C2051207tz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AntiBurnRemoveVivoConfig:%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C2051207tz() {
        this(false);
    }

    public C2051207tz(boolean z) {
        this.LIZ = z;
    }
}
