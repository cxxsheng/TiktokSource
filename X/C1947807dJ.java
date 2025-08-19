package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07dJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1947807dJ {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1947807dJ) {
            return CheckNpe.checkEqual(((C1947807dJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudienceStallInfo:%s,%s", LIZ());
    }

    public C1947807dJ(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
