package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C343901Fa {
    public static Object[] LIZ() {
        Boolean bool = Boolean.FALSE;
        Float fValueOf = Float.valueOf(0.0f);
        return new Object[]{bool, bool, fValueOf, fValueOf};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C343901Fa)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ForbiddenRegion:%s,%s,%s,%s", LIZ());
    }
}
