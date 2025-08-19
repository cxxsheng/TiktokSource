package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FY {
    public static Object[] LIZ() {
        Double dValueOf = Double.valueOf(0.0d);
        return new Object[]{0, 0, dValueOf, 0, dValueOf, 0, dValueOf, dValueOf, dValueOf, 0, dValueOf, dValueOf, 0, dValueOf, 0, 0, dValueOf, dValueOf, 0, 0, 0};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01FY)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudioMetricsThresholdParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }
}
