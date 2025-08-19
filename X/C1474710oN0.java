package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oN0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474710oN0 {

    @SerializedName("counter_id")
    public final String LIZ;

    @SerializedName("update_time")
    public final long LIZIZ;

    @SerializedName("start_time")
    public final long LIZJ;

    @SerializedName("expect_finish_time")
    public final long LIZLLL;

    @SerializedName("actual_finish_time")
    public final long LJ;

    @SerializedName("rule")
    public final C391201Xf LJFF;

    @SerializedName("top_contributors")
    public final List<C2522309nm> LJI;

    @SerializedName("points")
    public final List<C944240aZP> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1474710oN0)) {
            return false;
        }
        C1474710oN0 c1474710oN0 = (C1474710oN0) obj;
        return Intrinsics.areEqual(this.LIZ, c1474710oN0.LIZ) && this.LIZIZ == c1474710oN0.LIZIZ && this.LIZJ == c1474710oN0.LIZJ && this.LIZLLL == c1474710oN0.LIZLLL && this.LJ == c1474710oN0.LJ && Intrinsics.areEqual(this.LJFF, c1474710oN0.LJFF) && Intrinsics.areEqual(this.LJI, c1474710oN0.LJI) && Intrinsics.areEqual(this.LJII, c1474710oN0.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJ;
        int iHashCode2 = (((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        List<C944240aZP> list = this.LJII;
        return iHashCode2 + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CounterInfo(counterId=");
        sb.append(this.LIZ);
        sb.append(", updateTime=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", expectFinishTime=");
        sb.append(this.LIZLLL);
        sb.append(", actualFinishTime=");
        sb.append(this.LJ);
        sb.append(", rule=");
        sb.append(this.LJFF);
        sb.append(", topContributors=");
        sb.append(this.LJI);
        sb.append(", points=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public C1474710oN0() {
        this("0", 0L, 0L, 0L, 0L, new C391201Xf(0, "", "", CollectionsKt__CollectionsKt.emptyList()), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C1474710oN0(String counterId, long j, long j2, long j3, long j4, C391201Xf rule, List<C2522309nm> topContributors, List<C944240aZP> list) {
        Intrinsics.checkNotNullParameter(counterId, "counterId");
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(topContributors, "topContributors");
        this.LIZ = counterId;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
        this.LJFF = rule;
        this.LJI = topContributors;
        this.LJII = list;
    }
}
