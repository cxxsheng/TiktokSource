package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207532162t {

    @SerializedName("aweme")
    public final Aweme LIZ;

    @SerializedName("desc_string_object")
    public final C961610b1Q LIZIZ;

    @SerializedName("distance")
    public final String LIZJ;

    @SerializedName("collection_time")
    public final String LIZLLL;

    @SerializedName("poi_simple_info")
    public final SimplePoiInfoStruct LJ;

    @SerializedName("spu")
    public final PoiSpuStruct LJFF;

    @SerializedName("mob_data")
    public Map<String, String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207532162t)) {
            return false;
        }
        C207532162t c207532162t = (C207532162t) obj;
        return Intrinsics.areEqual(this.LIZ, c207532162t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c207532162t.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c207532162t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c207532162t.LIZLLL) && Intrinsics.areEqual(this.LJ, c207532162t.LJ) && Intrinsics.areEqual(this.LJFF, c207532162t.LJFF) && Intrinsics.areEqual(this.LJI, c207532162t.LJI);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        C961610b1Q c961610b1Q = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c961610b1Q == null ? 0 : c961610b1Q.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SimplePoiInfoStruct simplePoiInfoStruct = this.LJ;
        int iHashCode5 = (iHashCode4 + (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode())) * 31;
        PoiSpuStruct poiSpuStruct = this.LJFF;
        int iHashCode6 = (iHashCode5 + (poiSpuStruct == null ? 0 : poiSpuStruct.hashCode())) * 31;
        Map<String, String> map = this.LJI;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoCollectDiggCardStruct(aweme=");
        sb.append(this.LIZ);
        sb.append(", descString=");
        sb.append(this.LIZIZ);
        sb.append(", distance=");
        sb.append(this.LIZJ);
        sb.append(", likeTime=");
        sb.append(this.LIZLLL);
        sb.append(", poiInfo=");
        sb.append(this.LJ);
        sb.append(", spu=");
        sb.append(this.LJFF);
        sb.append(", mobData=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZ;
    }

    public final C961610b1Q LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJI;
    }

    public final SimplePoiInfoStruct LJ() {
        return this.LJ;
    }

    public final PoiSpuStruct LJFF() {
        return this.LJFF;
    }

    public C207532162t() {
        this(null, null, null, null, null, null, null);
    }

    public C207532162t(Aweme aweme, C961610b1Q c961610b1Q, String str, String str2, SimplePoiInfoStruct simplePoiInfoStruct, PoiSpuStruct poiSpuStruct, Map<String, String> map) {
        this.LIZ = aweme;
        this.LIZIZ = c961610b1Q;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = simplePoiInfoStruct;
        this.LJFF = poiSpuStruct;
        this.LJI = map;
    }
}
