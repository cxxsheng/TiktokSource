package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207535162w {

    @SerializedName("collect_type")
    public final int LIZ;

    @SerializedName("poi_simple_info")
    public final SimplePoiInfoStruct LIZIZ;

    @SerializedName("poi_spu_info")
    public final AnonymousClass1633 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207535162w)) {
            return false;
        }
        C207535162w c207535162w = (C207535162w) obj;
        return this.LIZ == c207535162w.LIZ && Intrinsics.areEqual(this.LIZIZ, c207535162w.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c207535162w.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        SimplePoiInfoStruct simplePoiInfoStruct = this.LIZIZ;
        int iHashCode = (i + (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode())) * 31;
        AnonymousClass1633 anonymousClass1633 = this.LIZJ;
        return iHashCode + (anonymousClass1633 != null ? anonymousClass1633.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCollectionStruct(collectType=");
        sb.append(this.LIZ);
        sb.append(", poiInfo=");
        sb.append(this.LIZIZ);
        sb.append(", spuInfoStruct=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final SimplePoiInfoStruct LIZJ() {
        return this.LIZIZ;
    }

    public final AnonymousClass1633 LIZLLL() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        String strLIZIZ;
        SimplePoiInfoStruct simplePoiInfoStruct = this.LIZIZ;
        if (simplePoiInfoStruct != null) {
            String poiId = simplePoiInfoStruct.getPoiId();
            if (poiId == null) {
                return "";
            }
            return poiId;
        }
        AnonymousClass1633 anonymousClass1633 = this.LIZJ;
        if (anonymousClass1633 == null || (strLIZIZ = anonymousClass1633.LIZIZ()) == null) {
            return "";
        }
        return strLIZIZ;
    }

    public C207535162w(int i, SimplePoiInfoStruct simplePoiInfoStruct, AnonymousClass1633 anonymousClass1633) {
        this.LIZ = i;
        this.LIZIZ = simplePoiInfoStruct;
        this.LIZJ = anonymousClass1633;
    }
}
