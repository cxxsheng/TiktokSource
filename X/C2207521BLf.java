package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207521BLf {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("type")
    public final int LIZIZ;

    @SerializedName("max_count")
    public final int LIZJ;

    @SerializedName("weak_day_array")
    public final List<Integer> LIZLLL;

    @SerializedName("strong_day_array")
    public final List<Integer> LJ;

    @SerializedName("version")
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2207521BLf)) {
            return false;
        }
        C2207521BLf c2207521BLf = (C2207521BLf) obj;
        return this.LIZ == c2207521BLf.LIZ && this.LIZIZ == c2207521BLf.LIZIZ && this.LIZJ == c2207521BLf.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2207521BLf.LIZLLL) && Intrinsics.areEqual(this.LJ, c2207521BLf.LJ) && this.LJFF == c2207521BLf.LJFF;
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        List<Integer> list = this.LIZLLL;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.LJ;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2EntryReturnStrongConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", maxCount=");
        sb.append(this.LIZJ);
        sb.append(", weakDayArray=");
        sb.append(this.LIZLLL);
        sb.append(", strongDayArray=");
        sb.append(this.LJ);
        sb.append(", version=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final List<Integer> LJFF() {
        return this.LIZLLL;
    }

    public C2207521BLf() {
        this(0, 0, 0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), 0);
    }

    public C2207521BLf(int i, int i2, int i3, List<Integer> list, List<Integer> list2, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = i4;
    }
}
