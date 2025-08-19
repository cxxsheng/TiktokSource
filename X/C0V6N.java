package X;

import com.ss.android.ugc.aweme.account.business.ui.TimerStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V6N, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V6N implements C0V3H {
    public final long LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final TimerStatus LIZLLL;

    public C0V6N() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0V6N) {
            return CheckNpe.checkEqual(((C0V6N) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountCountDownComponentUIState:%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C0V6N(int i) {
        this(0L, false, 1L, TimerStatus.NOT_STARTED);
    }

    public C0V6N(long j, boolean z, long j2, TimerStatus timerStatus) {
        Intrinsics.checkNotNullParameter(timerStatus, "timerStatus");
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = j2;
        this.LIZLLL = timerStatus;
    }

    public static C0V6N LIZ(C0V6N c0v6n, long j, boolean z, TimerStatus timerStatus, int i) {
        long j2;
        TimerStatus timerStatus2 = timerStatus;
        boolean z2 = z;
        long j3 = j;
        if ((i & 1) != 0) {
            j3 = c0v6n.LIZ;
        }
        if ((i & 2) != 0) {
            z2 = c0v6n.LIZIZ;
        }
        if ((i & 4) != 0) {
            j2 = c0v6n.LIZJ;
        } else {
            j2 = 0;
        }
        if ((i & 8) != 0) {
            timerStatus2 = c0v6n.LIZLLL;
        }
        c0v6n.getClass();
        Intrinsics.checkNotNullParameter(timerStatus2, "timerStatus");
        return new C0V6N(j3, z2, j2, timerStatus2);
    }
}
