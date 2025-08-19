package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01F4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01F4 {
    public static Object[] LIZ() {
        return new Object[]{null, 0L, null, Boolean.FALSE, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01F4)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimonAction:%s,%s,%s,%s,%s", LIZ());
    }
}
