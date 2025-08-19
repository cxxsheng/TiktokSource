package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0anc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953050anc {

    @SerializedName("card_id")
    public final String LIZ;

    @SerializedName("title_url")
    public final C370901Pk LIZIZ;

    @SerializedName("product_image_url")
    public final C370901Pk LIZJ;

    @SerializedName("width")
    public final Integer LIZLLL;

    @SerializedName("background")
    public final String LJ;

    @SerializedName("is_folding")
    public final Integer LJFF;

    @SerializedName("data")
    public final List<C953080anf> LJI;

    @SerializedName("event_params")
    public final Map<String, String> LJII;

    @SerializedName("extra_params")
    public final Map<String, String> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C953050anc)) {
            return false;
        }
        C953050anc c953050anc = (C953050anc) obj;
        return Intrinsics.areEqual(this.LIZ, c953050anc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c953050anc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c953050anc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c953050anc.LIZLLL) && Intrinsics.areEqual(this.LJ, c953050anc.LJ) && Intrinsics.areEqual(this.LJFF, c953050anc.LJFF) && Intrinsics.areEqual(this.LJI, c953050anc.LJI) && Intrinsics.areEqual(this.LJII, c953050anc.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c953050anc.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C370901Pk c370901Pk = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c370901Pk == null ? 0 : c370901Pk.hashCode())) * 31;
        C370901Pk c370901Pk2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c370901Pk2 == null ? 0 : c370901Pk2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C953080anf> list = this.LJI;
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

    public final List<C953080anf> LIZ() {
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

    public final C370901Pk LJ() {
        return this.LIZJ;
    }

    public final C370901Pk LJFF() {
        return this.LIZIZ;
    }

    public final Integer LJI() {
        return this.LIZLLL;
    }

    public final Integer LJII() {
        return this.LJFF;
    }

    public C953050anc() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C953050anc(String str, C370901Pk c370901Pk, C370901Pk c370901Pk2, Integer num, String str2, Integer num2, List<C953080anf> list, Map<String, String> map, Map<String, String> map2) {
        this.LIZ = str;
        this.LIZIZ = c370901Pk;
        this.LIZJ = c370901Pk2;
        this.LIZLLL = num;
        this.LJ = str2;
        this.LJFF = num2;
        this.LJI = list;
        this.LJII = map;
        this.LJIIIIZZ = map2;
    }
}
