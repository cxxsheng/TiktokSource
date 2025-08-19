package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16XG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16XG {

    @SerializedName("raw_data")
    public final String LIZ;

    @SerializedName("user_role")
    public final Integer LIZIZ;

    @SerializedName("default_text")
    public final String LIZJ;

    @SerializedName("search_spu_tab_info")
    public final C1919190zvu LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16XG)) {
            return false;
        }
        C16XG c16xg = (C16XG) obj;
        return Intrinsics.areEqual(this.LIZ, c16xg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16xg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16xg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16xg.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1919190zvu c1919190zvu = this.LIZLLL;
        return iHashCode3 + (c1919190zvu != null ? c1919190zvu.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpeedPoiPostPermission(rawData=");
        sb.append(this.LIZ);
        sb.append(", userType=");
        sb.append(this.LIZIZ);
        sb.append(", poiItemDefaultText=");
        sb.append(this.LIZJ);
        sb.append(", spuTabInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final C1919190zvu LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public C16XG(String str, Integer num, String str2, C1919190zvu c1919190zvu) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = c1919190zvu;
    }
}
