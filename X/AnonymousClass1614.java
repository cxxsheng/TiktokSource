package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiCommodity;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiOwner;
import com.ss.android.ugc.aweme.poi.model.PoiProductInfo;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1614, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1614 {

    @SerializedName("poi_data")
    public final PoiStruct LIZ;

    @SerializedName("poi_ext")
    public final PoiExtension LIZIZ;

    @SerializedName("product_info")
    public final PoiProductInfo LIZJ;

    @SerializedName("commodity")
    public final PoiCommodity LIZLLL;

    @SerializedName("poi_owner")
    public final PoiOwner LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1614)) {
            return false;
        }
        AnonymousClass1614 anonymousClass1614 = (AnonymousClass1614) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1614.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1614.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1614.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1614.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1614.LJ);
    }

    public final int hashCode() {
        PoiStruct poiStruct = this.LIZ;
        int iHashCode = (poiStruct == null ? 0 : poiStruct.hashCode()) * 31;
        PoiExtension poiExtension = this.LIZIZ;
        int iHashCode2 = (iHashCode + (poiExtension == null ? 0 : poiExtension.hashCode())) * 31;
        PoiProductInfo poiProductInfo = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (poiProductInfo == null ? 0 : poiProductInfo.hashCode())) * 31;
        PoiCommodity poiCommodity = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (poiCommodity == null ? 0 : poiCommodity.hashCode())) * 31;
        PoiOwner poiOwner = this.LJ;
        return iHashCode4 + (poiOwner != null ? poiOwner.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDetailCommonStruct(poiStruct=");
        sb.append(this.LIZ);
        sb.append(", poiExtension=");
        sb.append(this.LIZIZ);
        sb.append(", productInfo=");
        sb.append(this.LIZJ);
        sb.append(", poiCommodity=");
        sb.append(this.LIZLLL);
        sb.append(", poiOwner=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiCommodity LIZ() {
        return this.LIZLLL;
    }

    public final PoiExtension LIZIZ() {
        return this.LIZIZ;
    }

    public final PoiOwner LIZJ() {
        return this.LJ;
    }

    public final PoiStruct LIZLLL() {
        return this.LIZ;
    }

    public final PoiProductInfo LJ() {
        return this.LIZJ;
    }

    public AnonymousClass1614(PoiStruct poiStruct, PoiExtension poiExtension, PoiProductInfo poiProductInfo, PoiCommodity poiCommodity, PoiOwner poiOwner) {
        this.LIZ = poiStruct;
        this.LIZIZ = poiExtension;
        this.LIZJ = poiProductInfo;
        this.LIZLLL = poiCommodity;
        this.LJ = poiOwner;
    }
}
