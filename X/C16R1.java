package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16R1, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16R1 {

    @SerializedName("groupon_id")
    public final String LIZ;

    @SerializedName("collector_uid")
    public final String LIZIZ;

    @SerializedName("want")
    public final Boolean LIZJ;

    @SerializedName("favorite_life_info")
    public final Map<String, Object> LIZLLL;

    @SerializedName("life_mall_sub_page")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16R1)) {
            return false;
        }
        C16R1 c16r1 = (C16R1) obj;
        return Intrinsics.areEqual(this.LIZ, c16r1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16r1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16r1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16r1.LIZLLL) && Intrinsics.areEqual(this.LJ, c16r1.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectPostEntityParams(grouponId=");
        sb.append(this.LIZ);
        sb.append(", collectUid=");
        sb.append(this.LIZIZ);
        sb.append(", toCollect=");
        sb.append(this.LIZJ);
        sb.append(", favoriteLifeInfo=");
        sb.append(this.LIZLLL);
        sb.append(", lifeMallSubpage=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C16R1() {
        this(null, null, null, null, null);
    }

    public C16R1(String str, String str2, Boolean bool, Map<String, ? extends Object> map, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = map;
        this.LJ = str3;
    }
}
