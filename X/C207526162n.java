package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207526162n {

    @SerializedName("collect_type")
    public final int LIZ;

    @SerializedName("spu_info")
    public final PoiSpuStruct LIZIZ;

    @SerializedName("location_text")
    public final String LIZJ;

    @SerializedName("collection_time")
    public String LIZLLL;

    @SerializedName("collect_tag")
    public String LJ;
    public boolean LJFF;

    @SerializedName("is_frame_highlight")
    public boolean LJI;

    @SerializedName("tag_list")
    public List<C14SX> LJII;

    @SerializedName("mob_data")
    public Map<String, String> LJIIIIZZ;

    @SerializedName("aweme")
    public final Aweme LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207526162n)) {
            return false;
        }
        C207526162n c207526162n = (C207526162n) obj;
        return this.LIZ == c207526162n.LIZ && Intrinsics.areEqual(this.LIZIZ, c207526162n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c207526162n.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c207526162n.LIZLLL) && Intrinsics.areEqual(this.LJ, c207526162n.LJ) && this.LJFF == c207526162n.LJFF && this.LJI == c207526162n.LJI && Intrinsics.areEqual(this.LJII, c207526162n.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c207526162n.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c207526162n.LJIIIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        PoiSpuStruct poiSpuStruct = this.LIZIZ;
        int iHashCode = (i + (poiSpuStruct == null ? 0 : poiSpuStruct.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        List<C14SX> list = this.LJII;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        Aweme aweme = this.LJIIIZ;
        return iHashCode6 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCollectionGroupBuyStruct(collectType=");
        sb.append(this.LIZ);
        sb.append(", spuInfo=");
        sb.append(this.LIZIZ);
        sb.append(", locationText=");
        sb.append(this.LIZJ);
        sb.append(", collectionTime=");
        sb.append(this.LIZLLL);
        sb.append(", showLabelText=");
        sb.append(this.LJ);
        sb.append(", hasMobShow=");
        sb.append(this.LJFF);
        sb.append(", isFrameHighlight=");
        sb.append(this.LJI);
        sb.append(", tagList=");
        sb.append(this.LJII);
        sb.append(", mobData=");
        sb.append(this.LJIIIIZZ);
        sb.append(", aweme=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LJIIIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final PoiSpuStruct LJFF() {
        return this.LIZIZ;
    }

    public final List<C14SX> LJI() {
        return this.LJII;
    }

    public final boolean LJII() {
        return this.LJI;
    }

    public C207526162n() {
        this(-1, null, null, null, null, false, false, null, null, null);
    }

    public C207526162n(int i, PoiSpuStruct poiSpuStruct, String str, String str2, String str3, boolean z, boolean z2, List<C14SX> list, Map<String, String> map, Aweme aweme) {
        this.LIZ = i;
        this.LIZIZ = poiSpuStruct;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = list;
        this.LJIIIIZZ = map;
        this.LJIIIZ = aweme;
    }
}
