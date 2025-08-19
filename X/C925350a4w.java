package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.ECUrlModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925350a4w {

    @SerializedName("product_id")
    public final String LIZ;

    @SerializedName("product_title")
    public final String LIZIZ;

    @SerializedName("cover")
    public final ECUrlModel LIZJ;

    @SerializedName("product_link")
    public final String LIZLLL;

    @SerializedName("event_params")
    public final Map<String, String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C925350a4w)) {
            return false;
        }
        C925350a4w c925350a4w = (C925350a4w) obj;
        return Intrinsics.areEqual(this.LIZ, c925350a4w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c925350a4w.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c925350a4w.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c925350a4w.LIZLLL) && Intrinsics.areEqual(this.LJ, c925350a4w.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LJ;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewProduct(productId=");
        sb.append(this.LIZ);
        sb.append(", productTitle=");
        sb.append(this.LIZIZ);
        sb.append(", productCover=");
        sb.append(this.LIZJ);
        sb.append(", link=");
        sb.append(this.LIZLLL);
        sb.append(", eventParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final ECUrlModel LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C925350a4w() {
        this(null, null, null, null, null);
    }

    public C925350a4w(String str, String str2, ECUrlModel eCUrlModel, String str3, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = eCUrlModel;
        this.LIZLLL = str3;
        this.LJ = map;
    }
}
