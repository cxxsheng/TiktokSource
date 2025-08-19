package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985920bed {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardInfo(uniqueId=");
        sb.append(this.LIZ);
        sb.append(", latestImpressionTransportInfo=");
        sb.append(this.LIZIZ);
        sb.append(", timestamp=");
        sb.append(this.LIZJ);
        sb.append(", cardClick=");
        sb.append(this.LIZLLL);
        sb.append(", cardDislike=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C985920bed)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZ, ((C985920bed) obj).LIZ);
    }

    public static C985920bed LIZ(C985920bed c985920bed, long j, boolean z, int i) {
        String uniqueId;
        boolean z2;
        boolean z3 = z;
        long j2 = j;
        String str = null;
        if ((i & 1) != 0) {
            uniqueId = c985920bed.LIZ;
        } else {
            uniqueId = null;
        }
        if ((i & 2) != 0) {
            str = c985920bed.LIZIZ;
        }
        if ((i & 4) != 0) {
            j2 = c985920bed.LIZJ;
        }
        if ((i & 8) != 0) {
            z3 = c985920bed.LIZLLL;
        }
        if ((i & 16) != 0) {
            z2 = c985920bed.LJ;
        } else {
            z2 = false;
        }
        c985920bed.getClass();
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        return new C985920bed(j2, uniqueId, str, z3, z2);
    }

    public C985920bed(long j, String uniqueId, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.LIZ = uniqueId;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
