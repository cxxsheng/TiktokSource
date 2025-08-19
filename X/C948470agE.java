package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0agE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948470agE extends AbstractC948480agF {
    public final long LIZ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C948470agE) {
            return CheckNpe.checkEqual(((C948470agE) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DoubleIntLong$LongValue:%s", LIZJ());
    }

    public C948470agE(long j) {
        this.LIZ = j;
    }
}
