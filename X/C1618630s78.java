package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s78, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618630s78 {

    @SerializedName("lynx_url")
    public final String LIZ;

    @SerializedName("web_url")
    public final String LIZIZ;

    @SerializedName("product_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618630s78)) {
            return false;
        }
        C1618630s78 c1618630s78 = (C1618630s78) obj;
        return Intrinsics.areEqual(this.LIZ, c1618630s78.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618630s78.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618630s78.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowGoodsDetail(lynxUrl=");
        sb.append(this.LIZ);
        sb.append(", webUrl=");
        sb.append(this.LIZIZ);
        sb.append(", productId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1618630s78() {
        this(null, null, null);
    }

    public C1618630s78(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
