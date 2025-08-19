package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03V6, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03V6 {
    public int LIZ = 1;
    public long LIZIZ = -1;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03V6) {
            return CheckNpe.checkEqual(((C03V6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanGlobalPlayerListener$State:%s,%s", LIZ());
    }
}
