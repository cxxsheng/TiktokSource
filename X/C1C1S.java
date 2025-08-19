package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C1S, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C1S {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final List<Long> LJIIIZ;

    public C1C1S() {
        this(null, null, 0L, 0L, 0L, null, null, null, null, null, 1023);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1C1S) {
            return CheckNpe.checkEqual(((C1C1S) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatBallEventInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1C1S(String giftId, String giftType, long j, long j2, long j3, String str, String str2, String str3, String str4, List list, int i) {
        String activityId = str;
        String strategyId = str3;
        String activityName = str2;
        List taskIds = list;
        giftId = (i & 1) != 0 ? "" : giftId;
        giftType = (i & 2) != 0 ? "3" : giftType;
        j = (i & 4) != 0 ? 0L : j;
        j2 = (i & 8) != 0 ? 0L : j2;
        long j4 = (i & 16) == 0 ? j3 : 0L;
        activityId = (i & 32) != 0 ? "" : activityId;
        activityName = (i & 64) != 0 ? "" : activityName;
        strategyId = (i & 128) != 0 ? "" : strategyId;
        String subType = (i & 256) == 0 ? str4 : "";
        taskIds = (i & 512) != 0 ? CollectionsKt__CollectionsKt.emptyList() : taskIds;
        Intrinsics.checkNotNullParameter(giftId, "giftId");
        Intrinsics.checkNotNullParameter(giftType, "giftType");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(taskIds, "taskIds");
        this.LIZ = giftId;
        this.LIZIZ = giftType;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j4;
        this.LJFF = activityId;
        this.LJI = activityName;
        this.LJII = strategyId;
        this.LJIIIIZZ = subType;
        this.LJIIIZ = taskIds;
    }
}
