package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07rU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2035707rU {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2035707rU) {
            return CheckNpe.checkEqual(((C2035707rU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrBeautyGenderDetectEvent:%s", LIZ());
    }

    public C2035707rU(int i) {
        this.LIZ = i;
    }
}
