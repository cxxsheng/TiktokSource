package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FP {
    public final Object[] LIZ() {
        return new Object[]{null, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FP) {
            return CheckNpe.checkEqual(((C01FP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StartEndPointResult:%s,%s", LIZ());
    }
}
