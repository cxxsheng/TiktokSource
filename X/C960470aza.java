package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960470aza {
    public long LIZ = 0;
    public long LIZIZ = 0;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960470aza) {
            return CheckNpe.checkEqual(((C960470aza) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeStamps:%s,%s", LIZ());
    }
}
