package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Msa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586450Msa {

    @SerializedName("t_load_more_start")
    public final Long LIZ;

    @SerializedName("t_load_more_end")
    public final Long LIZIZ;

    @SerializedName("load_more_visible")
    public final Integer LIZJ;

    @SerializedName("t_load_more_visible")
    public final Long LIZLLL;

    @SerializedName("status")
    public final Integer LJ;

    @SerializedName("error_code")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C586450Msa)) {
            return false;
        }
        C586450Msa c586450Msa = (C586450Msa) obj;
        return Intrinsics.areEqual(this.LIZ, c586450Msa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c586450Msa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c586450Msa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c586450Msa.LIZLLL) && Intrinsics.areEqual(this.LJ, c586450Msa.LJ) && Intrinsics.areEqual(this.LJFF, c586450Msa.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadMoreAnalyseBean(loadMoreStart=");
        sb.append(this.LIZ);
        sb.append(", loadMoreEnd=");
        sb.append(this.LIZIZ);
        sb.append(", loadMoreVisible=");
        sb.append(this.LIZJ);
        sb.append(", loadMoreVisibleTime=");
        sb.append(this.LIZLLL);
        sb.append(", status=");
        sb.append(this.LJ);
        sb.append(", errCode=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C586450Msa() {
        this(null, null, null, null, null, null);
    }

    public C586450Msa(Long l, Long l2, Integer num, Long l3, Integer num2, Integer num3) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = num;
        this.LIZLLL = l3;
        this.LJ = num2;
        this.LJFF = num3;
    }
}
