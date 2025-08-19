package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968700bCr {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("freq_switches")
    public List<Integer> LIZIZ;

    @SerializedName("freq_time_s")
    public long LIZJ;

    @SerializedName("digg_types")
    public final List<Integer> LIZLLL;

    @SerializedName("play_over_types")
    public final List<Integer> LJ;

    @SerializedName("play_xs_types")
    public final List<Integer> LJFF;

    @SerializedName("persist_types")
    public final List<Integer> LJI;

    @SerializedName("optimize_run_pitaya")
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968700bCr)) {
            return false;
        }
        C968700bCr c968700bCr = (C968700bCr) obj;
        return this.LIZ == c968700bCr.LIZ && Intrinsics.areEqual(this.LIZIZ, c968700bCr.LIZIZ) && this.LIZJ == c968700bCr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c968700bCr.LIZLLL) && Intrinsics.areEqual(this.LJ, c968700bCr.LJ) && Intrinsics.areEqual(this.LJFF, c968700bCr.LJFF) && Intrinsics.areEqual(this.LJI, c968700bCr.LJI) && this.LJII == c968700bCr.LJII;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<Integer> list = this.LIZIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<Integer> list2 = this.LIZLLL;
        int iHashCode2 = (i2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Integer> list4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<Integer> list5 = this.LJI;
        return ((iHashCode4 + (list5 != null ? list5.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMFeedShareBarConfigV2(enabled=");
        sb.append(this.LIZ);
        sb.append(", freqSwitches=");
        sb.append(this.LIZIZ);
        sb.append(", freqTime=");
        sb.append(this.LIZJ);
        sb.append(", diggTypes=");
        sb.append(this.LIZLLL);
        sb.append(", playOverTypes=");
        sb.append(this.LJ);
        sb.append(", playXSTypes=");
        sb.append(this.LJFF);
        sb.append(", persistTypes=");
        sb.append(this.LJI);
        sb.append(", optimizeRunPitaya=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJII;
    }

    public final List<Integer> LJFF() {
        return this.LJI;
    }

    public final List<Integer> LJI() {
        return this.LJ;
    }

    public final List<Integer> LJII() {
        return this.LJFF;
    }

    public C968700bCr() {
        this(false, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2}), 0L, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 8}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 8}), CollectionsKt__CollectionsJVMKt.listOf(1), CollectionsKt__CollectionsJVMKt.listOf(9), false);
    }

    public C968700bCr(boolean z, List<Integer> list, long j, List<Integer> list2, List<Integer> list3, List<Integer> list4, List<Integer> list5, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = j;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = list4;
        this.LJI = list5;
        this.LJII = z2;
    }
}
