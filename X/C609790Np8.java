package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Np8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609790Np8 {

    @SerializedName("rank_id")
    public final Integer LIZ;

    @SerializedName("rank_text")
    public final String LIZIZ;

    @SerializedName("rank_schema")
    public final String LIZJ;

    @SerializedName("track_id")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609790Np8)) {
            return false;
        }
        C609790Np8 c609790Np8 = (C609790Np8) obj;
        return Intrinsics.areEqual(this.LIZ, c609790Np8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609790Np8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c609790Np8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c609790Np8.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopularRankInfoDTO(rankId=");
        sb.append(this.LIZ);
        sb.append(", rankText=");
        sb.append(this.LIZIZ);
        sb.append(", rankSchema=");
        sb.append(this.LIZJ);
        sb.append(", trackId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public C609790Np8() {
        this(null, null, null, null);
    }

    public C609790Np8(Integer num, String str, String str2, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num2;
    }
}
