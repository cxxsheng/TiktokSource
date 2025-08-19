package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Xh5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859600Xh5 {
    public final long LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;

    public C859600Xh5() {
        this(0L, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C859600Xh5) {
            return CheckNpe.checkEqual(((C859600Xh5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextSwitcherTriggerSpec:%s,%s,%s", LIZ());
    }

    public C859600Xh5(long j, int i) {
        j = (i & 2) != 0 ? 1000L : j;
        this.LIZ = 0L;
        this.LIZIZ = j;
        this.LIZJ = false;
    }
}
