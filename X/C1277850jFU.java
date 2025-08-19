package X;

import com.ss.android.ugc.aweme.dpf.ThreadPrioritySetter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jFU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277850jFU {
    public ThreadPrioritySetter LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1277850jFU) {
            return CheckNpe.checkEqual(((C1277850jFU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThreadPriorityInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1277850jFU(ThreadPrioritySetter setter, String threadName, int i, int i2, long j) {
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        this.LIZ = setter;
        this.LIZIZ = threadName;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = j;
        this.LJFF = 0L;
        this.LJI = 0L;
    }
}
