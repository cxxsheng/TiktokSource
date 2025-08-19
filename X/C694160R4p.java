package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0R4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694160R4p extends AbstractC694140R4n {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C694160R4p) {
            return CheckNpe.checkEqual(((C694160R4p) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FailedLogEvent$StopRecordDurationNegative:%s", LIZ());
    }

    public C694160R4p(long j) {
        this.LIZ = j;
    }
}
