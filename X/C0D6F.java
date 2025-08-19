package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D6F, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6F {

    @SerializedName("width")
    public final Integer LIZ;

    @SerializedName("height")
    public final Integer LIZIZ;

    @SerializedName("gravity")
    public final String LIZJ;

    @SerializedName("height_percent")
    public final Integer LIZLLL;

    @SerializedName("enable_content_rpx")
    public final Boolean LJ;

    @SerializedName("extra_json")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D6F)) {
            return false;
        }
        C0D6F c0d6f = (C0D6F) obj;
        return Intrinsics.areEqual(this.LIZ, c0d6f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d6f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d6f.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d6f.LIZLLL) && Intrinsics.areEqual(this.LJ, c0d6f.LJ) && Intrinsics.areEqual(this.LJFF, c0d6f.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FontDetails(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", gravity=");
        sb.append(this.LIZJ);
        sb.append(", heightPercent=");
        sb.append(this.LIZLLL);
        sb.append(", enableContentRpx=");
        sb.append(this.LJ);
        sb.append(", extraJson=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0D6F() {
        this(null, null, null, null, null, null);
    }

    public C0D6F(Integer num, Integer num2, String str, Integer num3, Boolean bool, String str2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = num3;
        this.LJ = bool;
        this.LJFF = str2;
    }
}
