package X;

import com.ss.android.ugc.aweme.closefriends.notes.bubble.StrategyID;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHX, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HHX {
    public final StrategyID LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1HHX() {
        long j = 0;
        this(null, false, j, j, j, 31);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1HHX) {
            return CheckNpe.checkEqual(((C1HHX) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BubbleShowState:%s,%s,%s,%s,%s", LIZIZ());
    }

    public C1HHX(StrategyID type, boolean z, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
    }

    public /* synthetic */ C1HHX(StrategyID strategyID, boolean z, long j, long j2, long j3, int i) {
        this((i & 1) != 0 ? StrategyID.UNKNOWN : strategyID, (i & 2) != 0 ? false : z, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? 0L : j2, (i & 16) == 0 ? j3 : 0L);
    }

    public static C1HHX LIZ(C1HHX c1hhx, boolean z, long j, long j2, long j3, int i) {
        StrategyID type;
        long j4 = j2;
        long j5 = j;
        long j6 = j3;
        boolean z2 = z;
        if ((i & 1) != 0) {
            type = c1hhx.LIZ;
        } else {
            type = null;
        }
        if ((i & 2) != 0) {
            z2 = c1hhx.LIZIZ;
        }
        if ((i & 4) != 0) {
            j5 = c1hhx.LIZJ;
        }
        if ((i & 8) != 0) {
            j4 = c1hhx.LIZLLL;
        }
        if ((i & 16) != 0) {
            j6 = c1hhx.LJ;
        }
        Intrinsics.checkNotNullParameter(type, "type");
        return new C1HHX(type, z2, j5, j4, j6);
    }
}
