package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2024607ph {

    @SerializedName("init_by_launch")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2024607ph) {
            return CheckNpe.checkEqual(((C2024607ph) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SifInitConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C2024607ph() {
        this(false);
    }

    public C2024607ph(boolean z) {
        this.LIZ = z;
    }
}
