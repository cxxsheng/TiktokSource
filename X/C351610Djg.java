package X;

import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Djg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351610Djg {
    public String LIZ;
    public C351660Djl LIZIZ;
    public ProductSelectPoiInfo LIZJ;
    public volatile C351940DkD LIZLLL;
    public final SkuPageState LJ;

    public C351610Djg() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C351610Djg)) {
            return false;
        }
        C351610Djg c351610Djg = (C351610Djg) obj;
        return Intrinsics.areEqual(this.LIZ, c351610Djg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c351610Djg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c351610Djg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c351610Djg.LIZLLL) && Intrinsics.areEqual(this.LJ, c351610Djg.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C351660Djl c351660Djl = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c351660Djl == null ? 0 : c351660Djl.hashCode())) * 31;
        ProductSelectPoiInfo productSelectPoiInfo = this.LIZJ;
        return ((((iHashCode2 + (productSelectPoiInfo == null ? 0 : productSelectPoiInfo.hashCode())) * 31) + (this.LIZLLL != null ? this.LIZLLL.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuYataStaticState(couponId=");
        sb.append(this.LIZ);
        sb.append(", cartInfo=");
        sb.append(this.LIZIZ);
        sb.append(", poiInfo=");
        sb.append(this.LIZJ);
        sb.append(", clickAfterUplink=");
        sb.append(this.LIZLLL);
        sb.append(", skuPageState=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C351610Djg(int i) {
        SkuPageState skuPageState = new SkuPageState();
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = skuPageState;
    }
}
