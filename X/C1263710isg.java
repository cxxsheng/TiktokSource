package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0isg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263710isg {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final long LJ;

    public C1263710isg() {
        this(31);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1263710isg) {
            return CheckNpe.checkEqual(((C1263710isg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppWatcher$Config:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1263710isg(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long millis;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 8) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if ((i & 16) != 0) {
            millis = TimeUnit.SECONDS.toMillis(5L);
        } else {
            millis = 0;
        }
        this(millis, z, z2, z3, z4);
    }

    public C1263710isg(long j, boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = j;
    }
}
