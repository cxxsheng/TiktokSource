package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02yA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C803102yA {
    public C803102yA() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{0};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C803102yA) {
            return CheckNpe.checkEqual(((C803102yA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerformanceMonitor$Record:%s", LIZ());
    }
}
