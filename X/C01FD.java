package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FD {
    public final Object[] LIZ() {
        return new Object[]{0L, 0L, 0L};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FD) {
            return CheckNpe.checkEqual(((C01FD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeJumpEvent:%s,%s,%s", LIZ());
    }
}
