package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cmn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328060Cmn {

    @SerializedName("according_product_id")
    public final String LIZ;

    @SerializedName("source")
    public final String LIZIZ;

    @SerializedName("type")
    public final String LIZJ;

    @SerializedName("room_id")
    public final String LIZLLL;

    @SerializedName("video_id")
    public final String LJ;

    @SerializedName("image_constraints_map")
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C328060Cmn)) {
            return false;
        }
        C328060Cmn c328060Cmn = (C328060Cmn) obj;
        return Intrinsics.areEqual(this.LIZ, c328060Cmn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c328060Cmn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c328060Cmn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c328060Cmn.LIZLLL) && Intrinsics.areEqual(this.LJ, c328060Cmn.LJ) && Intrinsics.areEqual(this.LJFF, c328060Cmn.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV3PromotionRecommendParam(accordingProductId=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", roomId=");
        sb.append(this.LIZLLL);
        sb.append(", videoId=");
        sb.append(this.LJ);
        sb.append(", imageConstraintsMap=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public C328060Cmn() {
        this(null, "", "", "", "", null);
    }

    public C328060Cmn(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = map;
    }
}
