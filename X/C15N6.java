package X;

import com.ss.android.ugc.aweme.im.streak.constant.StreakDataSource;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15N6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15N6 {
    public final C15NB LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final StreakDataSource LIZLLL;
    public final StreakState LJ;
    public long LJFF;
    public boolean LJI;
    public boolean LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C15N6() {
        long j = 0;
        this((C15NB) null, j, j, (StreakDataSource) (0 == true ? 1 : 0), 31);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15N6) {
            return CheckNpe.checkEqual(((C15N6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StreakOriginalData:%s,%s,%s,%s,%s", LIZ());
    }

    public C15N6(C15NB streakBizData, long j, long j2, StreakDataSource dataSource, StreakState realState) {
        Intrinsics.checkNotNullParameter(streakBizData, "streakBizData");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(realState, "realState");
        this.LIZ = streakBizData;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = dataSource;
        this.LJ = realState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C15N6(C15NB c15nb, long j, long j2, StreakDataSource streakDataSource, int i) {
        StreakState streakState;
        StreakDataSource streakDataSource2 = streakDataSource;
        long j3 = j;
        long j4 = j2;
        C15NB c15nb2 = c15nb;
        if ((i & 1) != 0) {
            int i2 = 0;
            c15nb2 = new C15NB(null, i2, 0 == true ? 1 : 0, i2, i2, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 262143);
        }
        j3 = (i & 2) != 0 ? 0L : j3;
        j4 = (i & 4) != 0 ? 0L : j4;
        streakDataSource2 = (i & 8) != 0 ? StreakDataSource.SERVER_EXT_SOURCE : streakDataSource2;
        if ((i & 16) != 0) {
            streakState = StreakState.LIGHT_DOWN;
        } else {
            streakState = null;
        }
        this(c15nb2, j3, j4, streakDataSource2, streakState);
    }
}
