package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Ib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C351801Ib {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C351801Ib) {
            return CheckNpe.checkEqual(((C351801Ib) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MsgEditPrePublish:%s", LIZ());
    }

    public C351801Ib(long j) {
        this.LIZ = j;
    }
}
