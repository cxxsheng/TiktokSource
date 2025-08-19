package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0j7x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273180j7x {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public C1273180j7x() {
        this(0L, 0L, 0L, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1273180j7x) {
            return CheckNpe.checkEqual(((C1273180j7x) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BigJankConfig:%s,%s,%s,%s", LIZ());
    }

    public C1273180j7x(long j, long j2, long j3, int i) {
        j = (i & 1) != 0 ? 300L : j;
        j2 = (i & 2) != 0 ? 30L : j2;
        j3 = (i & 4) != 0 ? 5000L : j3;
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = false;
    }
}
