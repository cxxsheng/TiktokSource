package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335560kkZ {

    @SerializedName("material_type")
    public final Integer LIZ;

    @SerializedName("material_id")
    public final String LIZIZ;

    @SerializedName("mv_type")
    public final Integer LIZJ;

    @SerializedName("aigc_type")
    public final Integer LIZLLL;

    @SerializedName("game_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1335560kkZ)) {
            return false;
        }
        C1335560kkZ c1335560kkZ = (C1335560kkZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1335560kkZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1335560kkZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1335560kkZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1335560kkZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1335560kkZ.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectMaterial(materialType=");
        sb.append(this.LIZ);
        sb.append(", materialId=");
        sb.append(this.LIZIZ);
        sb.append(", mvType=");
        sb.append(this.LIZJ);
        sb.append(", aigcType=");
        sb.append(this.LIZLLL);
        sb.append(", gameId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1335560kkZ() {
        this(null, null, null, null, null);
    }

    public C1335560kkZ(Integer num, String str, Integer num2, Integer num3, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = str2;
    }
}
