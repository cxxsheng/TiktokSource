package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiServiceFlag;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1633, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1633 {

    @SerializedName("status")
    public final int LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    @SerializedName("spu_id")
    public final String LIZJ;

    @SerializedName("supplier_id")
    public final String LIZLLL;

    @SerializedName("name")
    public final String LJ;

    @SerializedName("status_description")
    public final String LJFF;

    @SerializedName("poi_id")
    public final String LJI;

    @SerializedName("poi_name")
    public final String LJII;

    @SerializedName("poi_simple_info")
    public final SimplePoiInfoStruct LJIIIIZZ;

    @SerializedName("image_urls")
    public final List<UrlModel> LJIIIZ;

    @SerializedName("icon_service_type_list")
    public final List<PoiServiceFlag> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1633)) {
            return false;
        }
        AnonymousClass1633 anonymousClass1633 = (AnonymousClass1633) obj;
        return this.LIZ == anonymousClass1633.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass1633.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1633.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1633.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1633.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass1633.LJFF) && Intrinsics.areEqual(this.LJI, anonymousClass1633.LJI) && Intrinsics.areEqual(this.LJII, anonymousClass1633.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, anonymousClass1633.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, anonymousClass1633.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, anonymousClass1633.LJIIJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        SimplePoiInfoStruct simplePoiInfoStruct = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode())) * 31;
        List<UrlModel> list = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        List<PoiServiceFlag> list2 = this.LJIIJ;
        return iHashCode9 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "PoiSpuSimpleStruct(status=" + this.LIZ + ", url=" + this.LIZIZ + ", spuId=" + this.LIZJ + ", supplierId=" + this.LIZLLL + ", name=" + this.LJ + ", statusDesc=" + this.LJFF + ", poiId=" + this.LJI + ", poiName=" + this.LJII + ", poiSimpleInfo=" + this.LJIIIIZZ + ", imageUrls=" + this.LJIIIZ + ", poiServiceFlags=" + this.LJIIJ + ')';
    }

    public final List<UrlModel> LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final List<PoiServiceFlag> LIZJ() {
        return this.LJIIJ;
    }

    public final SimplePoiInfoStruct LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final String LJIIIZ() {
        return this.LIZIZ;
    }

    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LJII);
        sb.append(']');
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass1633(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, SimplePoiInfoStruct simplePoiInfoStruct, List<? extends UrlModel> list, List<PoiServiceFlag> list2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = simplePoiInfoStruct;
        this.LJIIIZ = list;
        this.LJIIJ = list2;
    }
}
