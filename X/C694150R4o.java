package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0R4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694150R4o extends AbstractC694140R4n {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C694150R4o) {
            return CheckNpe.checkEqual(((C694150R4o) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FailedLogEvent$ProcessRunningError:%s", LIZ());
    }

    public C694150R4o(int i) {
        this.LIZ = i;
    }
}
