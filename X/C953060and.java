package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0and, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953060and {

    @SerializedName("card_id")
    public final String LIZ;

    @SerializedName("title_url")
    public final C371001Pl LIZIZ;

    @SerializedName("product_image_url")
    public final C371001Pl LIZJ;

    @SerializedName("width")
    public final Integer LIZLLL;

    @SerializedName("background")
    public final String LJ;

    @SerializedName("is_folding")
    public final Integer LJFF;

    @SerializedName("data")
    public final List<C953090ang> LJI;

    @SerializedName("event_params")
    public final Map<String, String> LJII;

    @SerializedName("extra_params")
    public final Map<String, String> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C953060and)) {
            return false;
        }
        C953060and c953060and = (C953060and) obj;
        return Intrinsics.areEqual(this.LIZ, c953060and.LIZ) && Intrinsics.areEqual(this.LIZIZ, c953060and.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c953060and.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c953060and.LIZLLL) && Intrinsics.areEqual(this.LJ, c953060and.LJ) && Intrinsics.areEqual(this.LJFF, c953060and.LJFF) && Intrinsics.areEqual(this.LJI, c953060and.LJI) && Intrinsics.areEqual(this.LJII, c953060and.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c953060and.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C371001Pl c371001Pl = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c371001Pl == null ? 0 : c371001Pl.hashCode())) * 31;
        C371001Pl c371001Pl2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c371001Pl2 == null ? 0 : c371001Pl2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C953090ang> list = this.LJI;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJIIIIZZ;
        return iHashCode8 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerData(cardId=");
        sb.append(this.LIZ);
        sb.append(", titleUrl=");
        sb.append(this.LIZIZ);
        sb.append(", productImageUrl=");
        sb.append(this.LIZJ);
        sb.append(", width=");
        sb.append(this.LIZLLL);
        sb.append(", background=");
        sb.append(this.LJ);
        sb.append(", is_folding=");
        sb.append(this.LJFF);
        sb.append(", attrInfoList=");
        sb.append(this.LJI);
        sb.append(", eventParams=");
        sb.append(this.LJII);
        sb.append(", extraParams=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C953090ang> LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJII;
    }

    public final C371001Pl LJ() {
        return this.LIZJ;
    }

    public final C371001Pl LJFF() {
        return this.LIZIZ;
    }

    public final Integer LJI() {
        return this.LIZLLL;
    }

    public final Integer LJII() {
        return this.LJFF;
    }

    public C953060and() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C953060and(String str, C371001Pl c371001Pl, C371001Pl c371001Pl2, Integer num, String str2, Integer num2, List<C953090ang> list, Map<String, String> map, Map<String, String> map2) {
        this.LIZ = str;
        this.LIZIZ = c371001Pl;
        this.LIZJ = c371001Pl2;
        this.LIZLLL = num;
        this.LJ = str2;
        this.LJFF = num2;
        this.LJI = list;
        this.LJII = map;
        this.LJIIIIZZ = map2;
    }
}
