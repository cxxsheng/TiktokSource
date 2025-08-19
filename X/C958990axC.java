package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958990axC {

    @SerializedName("enable_security_signs")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958990axC) {
            return CheckNpe.checkEqual(((C958990axC) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameSecuritySignProgressConfig:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C958990axC() {
        this(0);
    }

    public C958990axC(int i) {
        this.LIZ = i;
    }
}
