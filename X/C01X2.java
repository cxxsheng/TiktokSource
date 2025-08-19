package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01X2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01X2 {

    @SerializedName("origin_price")
    public final C01LH LIZ;

    @SerializedName("price")
    public final C01LH LIZIZ;

    @SerializedName("price_suffix_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01X2)) {
            return false;
        }
        C01X2 c01x2 = (C01X2) obj;
        return Intrinsics.areEqual(this.LIZ, c01x2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01x2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01x2.LIZJ);
    }

    public final int hashCode() {
        C01LH c01lh = this.LIZ;
        int iHashCode = (c01lh == null ? 0 : c01lh.hashCode()) * 31;
        C01LH c01lh2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c01lh2 == null ? 0 : c01lh2.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnchorCardPriceInfo(originPrice=");
        sb.append(this.LIZ);
        sb.append(", price=");
        sb.append(this.LIZIZ);
        sb.append(", priceSuffixText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01X2() {
        this(null, null, null);
    }

    public C01X2(C01LH c01lh, C01LH c01lh2, String str) {
        this.LIZ = c01lh;
        this.LIZIZ = c01lh2;
        this.LIZJ = str;
    }
}
