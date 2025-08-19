package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180850gj2 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("start_time")
    public final Float LIZIZ;

    @SerializedName("end_time")
    public final Float LIZJ;

    @SerializedName("confidence")
    public final Float LIZLLL;

    @SerializedName("is_interim")
    public final Boolean LJ;

    @SerializedName("is_soft_finished")
    public final Boolean LJFF;

    @SerializedName("index")
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1180850gj2)) {
            return false;
        }
        C1180850gj2 c1180850gj2 = (C1180850gj2) obj;
        return Intrinsics.areEqual(this.LIZ, c1180850gj2.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1180850gj2.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1180850gj2.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c1180850gj2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1180850gj2.LJ) && Intrinsics.areEqual(this.LJFF, c1180850gj2.LJFF) && Intrinsics.areEqual(this.LJI, c1180850gj2.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LJI;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SAMIResultData(text=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(", confidence=");
        sb.append(this.LIZLLL);
        sb.append(", isInterim=");
        sb.append(this.LJ);
        sb.append(", isSoftFinished=");
        sb.append(this.LJFF);
        sb.append(", index=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final Boolean LIZJ() {
        return this.LJFF;
    }

    public C1180850gj2() {
        this(null, null, null, null, null, null, null);
    }

    public C1180850gj2(String str, Float f, Float f2, Float f3, Boolean bool, Boolean bool2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = bool;
        this.LJFF = bool2;
        this.LJI = num;
    }
}
