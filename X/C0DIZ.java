package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DIZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DIZ {

    @SerializedName("price")
    public final Long LIZ;

    @SerializedName("price_prefix")
    public final String LIZIZ;

    @SerializedName("market_price")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DIZ)) {
            return false;
        }
        C0DIZ c0diz = (C0DIZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0diz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0diz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0diz.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceInfo(price=");
        sb.append(this.LIZ);
        sb.append(", pricePrefix=");
        sb.append(this.LIZIZ);
        sb.append(", marketPrice=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C0DIZ() {
        this(null, null, null);
    }

    public C0DIZ(Long l, String str, String str2) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
