package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20661315mK {

    @SerializedName("share_price")
    public final Long LIZ;

    @SerializedName("origin_price")
    public final Long LIZIZ;

    @SerializedName("share_price_desc")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20661315mK)) {
            return false;
        }
        C20661315mK c20661315mK = (C20661315mK) obj;
        return Intrinsics.areEqual(this.LIZ, c20661315mK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20661315mK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20661315mK.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePriceInfo(sharePrice=");
        sb.append(this.LIZ);
        sb.append(", originPrice=");
        sb.append(this.LIZIZ);
        sb.append(", sharePriceDesc=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C20661315mK() {
        this(null, null, null);
    }

    public C20661315mK(Long l, Long l2, String str) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
    }
}
