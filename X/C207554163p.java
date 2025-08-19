package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.163p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207554163p {

    @SerializedName("pic_large")
    public final PoiImageUrlModel LIZ;

    @SerializedName("pic_medium")
    public final PoiImageUrlModel LIZIZ;

    @SerializedName("pic_small")
    public final PoiImageUrlModel LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207554163p)) {
            return false;
        }
        C207554163p c207554163p = (C207554163p) obj;
        return Intrinsics.areEqual(this.LIZ, c207554163p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c207554163p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c207554163p.LIZJ);
    }

    public final int hashCode() {
        PoiImageUrlModel poiImageUrlModel = this.LIZ;
        int iHashCode = (poiImageUrlModel == null ? 0 : poiImageUrlModel.hashCode()) * 31;
        PoiImageUrlModel poiImageUrlModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (poiImageUrlModel2 == null ? 0 : poiImageUrlModel2.hashCode())) * 31;
        PoiImageUrlModel poiImageUrlModel3 = this.LIZJ;
        return iHashCode2 + (poiImageUrlModel3 != null ? poiImageUrlModel3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiNavigationCoverImage(picLarge=");
        sb.append(this.LIZ);
        sb.append(", picMedium=");
        sb.append(this.LIZIZ);
        sb.append(", picSmall=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiImageUrlModel LIZ() {
        return this.LIZ;
    }

    public final PoiImageUrlModel LIZIZ() {
        return this.LIZIZ;
    }

    public final PoiImageUrlModel LIZJ() {
        return this.LIZJ;
    }

    public C207554163p() {
        this(null, null, null);
    }

    public C207554163p(PoiImageUrlModel poiImageUrlModel, PoiImageUrlModel poiImageUrlModel2, PoiImageUrlModel poiImageUrlModel3) {
        this.LIZ = poiImageUrlModel;
        this.LIZIZ = poiImageUrlModel2;
        this.LIZJ = poiImageUrlModel3;
    }
}
