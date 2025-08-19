package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0R4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694070R4g extends AbstractC694140R4n {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C694070R4g) {
            return CheckNpe.checkEqual(((C694070R4g) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FailedLogEvent$StartRecordFailed:%s", LIZ());
    }

    public C694070R4g(int i) {
        this.LIZ = i;
    }
}
