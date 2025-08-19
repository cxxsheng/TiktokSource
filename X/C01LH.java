package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LH {

    @SerializedName("currency_sign")
    public final String LIZ;

    @SerializedName("value")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01LH)) {
            return false;
        }
        C01LH c01lh = (C01LH) obj;
        return Intrinsics.areEqual(this.LIZ, c01lh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01lh.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnchorCardPrice(currencySign=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01LH() {
        this(null, 0L);
    }

    public C01LH(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
