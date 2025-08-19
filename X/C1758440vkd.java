package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vkd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758440vkd {
    public final int LIZ;
    public final String LIZIZ;
    public final Throwable LIZJ;
    public final long LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758440vkd) {
            return CheckNpe.checkEqual(((C1758440vkd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendFailCacheData:%s,%s,%s,%s,%s", LIZ());
    }

    public C1758440vkd(int i, long j, long j2, String activityId, Throwable throwable) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.LIZ = i;
        this.LIZIZ = activityId;
        this.LIZJ = throwable;
        this.LIZLLL = j;
        this.LJ = j2;
    }
}
