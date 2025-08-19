package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1CYQ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYQ {
    public final long LIZ;
    public final long LIZIZ;
    public final C2016407oN LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CYQ) {
            return CheckNpe.checkEqual(((C1CYQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClickResult:%s,%s,%s", LIZ());
    }

    public C1CYQ(long j, long j2, C2016407oN c2016407oN) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = c2016407oN;
    }
}
