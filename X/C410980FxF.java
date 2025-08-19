package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PoiServiceButtonStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410980FxF {

    @SerializedName("poi_id")
    public final String LIZ;

    @SerializedName("poi_info")
    public final SimplePoiInfoStruct LIZIZ;

    @SerializedName("aweme_info")
    public final Aweme LIZJ;

    @SerializedName("poi_service_button")
    public final PoiServiceButtonStruct LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C410980FxF)) {
            return false;
        }
        C410980FxF c410980FxF = (C410980FxF) obj;
        return Intrinsics.areEqual(this.LIZ, c410980FxF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c410980FxF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c410980FxF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c410980FxF.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Aweme aweme = this.LIZJ;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        PoiServiceButtonStruct poiServiceButtonStruct = this.LIZLLL;
        return iHashCode2 + (poiServiceButtonStruct != null ? poiServiceButtonStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankPoiInfoStruct(poiId=");
        sb.append(this.LIZ);
        sb.append(", poi=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(", serviceBtn=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZJ;
    }

    public final SimplePoiInfoStruct LIZIZ() {
        return this.LIZIZ;
    }

    public C410980FxF(String poiId, SimplePoiInfoStruct poi, Aweme aweme, PoiServiceButtonStruct poiServiceButtonStruct) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(poi, "poi");
        this.LIZ = poiId;
        this.LIZIZ = poi;
        this.LIZJ = aweme;
        this.LIZLLL = poiServiceButtonStruct;
    }
}
