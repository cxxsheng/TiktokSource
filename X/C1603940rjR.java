package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603940rjR {
    public final boolean LIZ;
    public final Map<String, Long> LIZIZ;
    public final Map<String, Long> LIZJ;
    public final Map<String, C1604260rjx> LIZLLL;
    public final Map<String, Long> LJ;
    public final Map<String, C1604260rjx> LJFF;

    public C1603940rjR() {
        this(false, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1603940rjR) {
            return CheckNpe.checkEqual(((C1603940rjR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrequencyConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1603940rjR(boolean z, int i) {
        HashMap maxWaitingTime;
        HashMap maxTimesForScene;
        HashMap timeGapConfigForScene;
        HashMap maxTimesForType;
        z = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            maxWaitingTime = new HashMap();
        } else {
            maxWaitingTime = null;
        }
        if ((i & 4) != 0) {
            maxTimesForScene = new HashMap();
        } else {
            maxTimesForScene = null;
        }
        if ((i & 8) != 0) {
            timeGapConfigForScene = new HashMap();
        } else {
            timeGapConfigForScene = null;
        }
        if ((i & 16) != 0) {
            maxTimesForType = new HashMap();
        } else {
            maxTimesForType = null;
        }
        HashMap timesGapConfigForType = (i & 32) != 0 ? new HashMap() : null;
        Intrinsics.checkNotNullParameter(maxWaitingTime, "maxWaitingTime");
        Intrinsics.checkNotNullParameter(maxTimesForScene, "maxTimesForScene");
        Intrinsics.checkNotNullParameter(timeGapConfigForScene, "timeGapConfigForScene");
        Intrinsics.checkNotNullParameter(maxTimesForType, "maxTimesForType");
        Intrinsics.checkNotNullParameter(timesGapConfigForType, "timesGapConfigForType");
        this.LIZ = z;
        this.LIZIZ = maxWaitingTime;
        this.LIZJ = maxTimesForScene;
        this.LIZLLL = timeGapConfigForScene;
        this.LJ = maxTimesForType;
        this.LJFF = timesGapConfigForType;
    }
}
