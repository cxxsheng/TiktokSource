package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07k6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1989907k6 {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1989907k6) {
            return CheckNpe.checkEqual(((C1989907k6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileInviteState:%s,%s", LIZ());
    }

    public C1989907k6(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
