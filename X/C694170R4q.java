package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0R4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694170R4q extends AbstractC694140R4n {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C694170R4q) {
            return CheckNpe.checkEqual(((C694170R4q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FailedLogEvent$StopRecordReturnNegative:%s", LIZ());
    }

    public C694170R4q(long j) {
        this.LIZ = j;
    }
}
