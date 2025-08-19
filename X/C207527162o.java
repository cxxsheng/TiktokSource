package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207527162o {

    @SerializedName("collect_type")
    public final int LIZ;

    @SerializedName("poi_simple_info")
    public final SimplePoiInfoStruct LIZIZ;

    @SerializedName("poi_spu_info")
    public final AnonymousClass1633 LIZJ;

    @SerializedName("aweme")
    public final Aweme LIZLLL;

    @SerializedName("map_icon")
    public final C408550FtK LJ;

    @SerializedName("spu")
    public final PoiSpuStruct LJFF;

    @SerializedName("collection_time")
    public final String LJI;

    @SerializedName("aweme_list")
    public final List<Aweme> LJII;

    @SerializedName("display_style")
    public final int LJIIIIZZ;

    @SerializedName("poi_combo")
    public final C964850b6e LJIIIZ;

    @SerializedName("collect_tag")
    public String LJIIJ;

    @SerializedName("is_frame_highlight")
    public boolean LJIIJJI;

    @SerializedName("tag_list")
    public List<C14SX> LJIIL;

    @SerializedName("mob_data")
    public Map<String, String> LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207527162o)) {
            return false;
        }
        C207527162o c207527162o = (C207527162o) obj;
        return this.LIZ == c207527162o.LIZ && Intrinsics.areEqual(this.LIZIZ, c207527162o.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c207527162o.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c207527162o.LIZLLL) && Intrinsics.areEqual(this.LJ, c207527162o.LJ) && Intrinsics.areEqual(this.LJFF, c207527162o.LJFF) && Intrinsics.areEqual(this.LJI, c207527162o.LJI) && Intrinsics.areEqual(this.LJII, c207527162o.LJII) && this.LJIIIIZZ == c207527162o.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c207527162o.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c207527162o.LJIIJ) && this.LJIIJJI == c207527162o.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c207527162o.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c207527162o.LJIILIIL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        SimplePoiInfoStruct simplePoiInfoStruct = this.LIZIZ;
        int iHashCode = (i + (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode())) * 31;
        AnonymousClass1633 anonymousClass1633 = this.LIZJ;
        int iHashCode2 = (iHashCode + (anonymousClass1633 == null ? 0 : anonymousClass1633.hashCode())) * 31;
        Aweme aweme = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        C408550FtK c408550FtK = this.LJ;
        int iHashCode4 = (iHashCode3 + (c408550FtK == null ? 0 : c408550FtK.hashCode())) * 31;
        PoiSpuStruct poiSpuStruct = this.LJFF;
        int iHashCode5 = (iHashCode4 + (poiSpuStruct == null ? 0 : poiSpuStruct.hashCode())) * 31;
        String str = this.LJI;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        List<Aweme> list = this.LJII;
        int iHashCode7 = (((iHashCode6 + (list == null ? 0 : list.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        C964850b6e c964850b6e = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (c964850b6e == null ? 0 : c964850b6e.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode9 = (((iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        List<C14SX> list2 = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, String> map = this.LJIILIIL;
        return iHashCode10 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "PoiCollectionStruct(collectType=" + this.LIZ + ", poiInfo=" + this.LIZIZ + ", spuInfoStruct=" + this.LIZJ + ", aweme=" + this.LIZLLL + ", map_icon=" + this.LJ + ", spuInfo=" + this.LJFF + ", collectionTime=" + this.LJI + ", awemeList=" + this.LJII + ", displayStyle=" + this.LJIIIIZZ + ", poiCategory=" + this.LJIIIZ + ", showLabelText=" + this.LJIIJ + ", isFrameHighlight=" + this.LJIIJJI + ", tagList=" + this.LJIIL + ", mobData=" + this.LJIILIIL + ')';
    }

    public final Aweme LIZ() {
        return this.LIZLLL;
    }

    public final List<Aweme> LIZIZ() {
        return this.LJII;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final Map<String, String> LJ() {
        return this.LJIILIIL;
    }

    public final C964850b6e LJFF() {
        return this.LJIIIZ;
    }

    public final SimplePoiInfoStruct LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LJIIJ;
    }

    public final PoiSpuStruct LJIIIIZZ() {
        return this.LJFF;
    }

    public final AnonymousClass1633 LJIIIZ() {
        return this.LIZJ;
    }

    public final List<C14SX> LJIIJ() {
        return this.LJIIL;
    }

    public final boolean LJIIJJI() {
        return this.LJIIJJI;
    }

    public C207527162o() {
        this(-1, null, null, null, null, null, null, null, 0, null, null, false, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C207527162o(int i, SimplePoiInfoStruct simplePoiInfoStruct, AnonymousClass1633 anonymousClass1633, Aweme aweme, C408550FtK c408550FtK, PoiSpuStruct poiSpuStruct, String str, List<? extends Aweme> list, int i2, C964850b6e c964850b6e, String str2, boolean z, List<C14SX> list2, Map<String, String> map) {
        this.LIZ = i;
        this.LIZIZ = simplePoiInfoStruct;
        this.LIZJ = anonymousClass1633;
        this.LIZLLL = aweme;
        this.LJ = c408550FtK;
        this.LJFF = poiSpuStruct;
        this.LJI = str;
        this.LJII = list;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = c964850b6e;
        this.LJIIJ = str2;
        this.LJIIJJI = z;
        this.LJIIL = list2;
        this.LJIILIIL = map;
    }
}
