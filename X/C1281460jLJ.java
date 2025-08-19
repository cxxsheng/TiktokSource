package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jLJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281460jLJ {

    @SerializedName("o_url")
    public String LIZ;

    @SerializedName("scene_name")
    public String LIZIZ;

    @SerializedName("from_type")
    public Integer LIZJ;

    @SerializedName("stage")
    public Integer LIZLLL;

    @SerializedName("is_cold_launch")
    public Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1281460jLJ)) {
            return false;
        }
        C1281460jLJ c1281460jLJ = (C1281460jLJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1281460jLJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1281460jLJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1281460jLJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1281460jLJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1281460jLJ.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeeplinkData(url=");
        sb.append(this.LIZ);
        sb.append(", scene_name=");
        sb.append(this.LIZIZ);
        sb.append(", from_type=");
        sb.append(this.LIZJ);
        sb.append(", stage=");
        sb.append(this.LIZLLL);
        sb.append(", is_cold_launch=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public C1281460jLJ() {
        this("", "", -1, -1, Boolean.FALSE);
    }

    public C1281460jLJ(String str, String str2, Integer num, Integer num2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = bool;
    }
}
