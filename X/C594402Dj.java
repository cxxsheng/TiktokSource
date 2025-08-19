package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02Dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C594402Dj extends AbstractC594302Di {
    public final Object[] LIZ() {
        return new Object[]{0L};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C594402Dj) {
            return CheckNpe.checkEqual(((C594402Dj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExtractionStrategy$IntervalBasedStrategy:%s", LIZ());
    }
}
