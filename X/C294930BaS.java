package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0BaS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294930BaS {
    public final boolean LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public C294930BaS() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C294930BaS) {
            return CheckNpe.checkEqual(((C294930BaS) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaidLinkMicState:%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C294930BaS(int i) {
        this(false, 0L, 0L, false);
    }

    public static C294930BaS LIZ(C294930BaS c294930BaS, int i) {
        boolean z;
        long j;
        boolean z2 = false;
        if ((i & 1) != 0) {
            z = c294930BaS.LIZ;
        } else {
            z = false;
        }
        long j2 = 0;
        if ((i & 2) != 0) {
            j = c294930BaS.LIZIZ;
        } else {
            j = 0;
        }
        if ((i & 4) != 0) {
            j2 = c294930BaS.LIZJ;
        }
        if ((i & 8) != 0) {
            z2 = c294930BaS.LIZLLL;
        }
        return new C294930BaS(z, j, j2, z2);
    }

    public C294930BaS(boolean z, long j, long j2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = z2;
    }
}
