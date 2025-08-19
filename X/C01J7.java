package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01J7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01J7 {
    public static Object[] LIZ() {
        Float fValueOf = Float.valueOf(0.0f);
        return new Object[]{null, fValueOf, null, fValueOf, fValueOf, fValueOf, fValueOf};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01J7)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BrandView$BrandItem:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }
}
