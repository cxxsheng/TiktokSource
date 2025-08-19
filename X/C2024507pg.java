package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2024507pg {

    @SerializedName("install_stack_enable")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2024507pg) {
            return CheckNpe.checkEqual(((C2024507pg) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InstallStackConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C2024507pg() {
        this(false);
    }

    public C2024507pg(boolean z) {
        this.LIZ = z;
    }
}
