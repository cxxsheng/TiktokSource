package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2031107qk {
    public long LIZ = 0;
    public boolean LIZIZ = false;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2031107qk) {
            return CheckNpe.checkEqual(((C2031107qk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VisitEventStep:%s,%s", LIZ());
    }
}
