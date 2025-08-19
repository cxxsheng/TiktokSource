package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oN6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474770oN6 {

    @SerializedName("counter_id")
    public final String LIZ;

    @SerializedName("points")
    public final List<C944240aZP> LIZIZ;

    @SerializedName("update_time")
    public final long LIZJ;

    @SerializedName("expect_finish_time")
    public final long LIZLLL;

    @SerializedName("actual_finish_time")
    public final long LJ;

    @SerializedName("left_reset_time")
    public final int LJFF;
    public final boolean LJI;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1474770oN6) {
            return CheckNpe.checkEqual(((C1474770oN6) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScoreCountingMessage:%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final List<C944240aZP> LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public C1474770oN6() {
        this("0", CollectionsKt__CollectionsKt.emptyList(), 0L, 0L, 0L, 60, false);
    }

    public C1474770oN6(String counterId, List<C944240aZP> points, long j, long j2, long j3, int i, boolean z) {
        Intrinsics.checkNotNullParameter(counterId, "counterId");
        Intrinsics.checkNotNullParameter(points, "points");
        this.LIZ = counterId;
        this.LIZIZ = points;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = i;
        this.LJI = z;
    }
}
