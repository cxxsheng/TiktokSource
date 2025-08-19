package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618740s7J {

    @SerializedName("lynx_url")
    public final String LIZ;

    @SerializedName("web_url")
    public final String LIZIZ;

    @SerializedName("product_id")
    public final String LIZJ;

    @SerializedName("mp_id")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618740s7J)) {
            return false;
        }
        C1618740s7J c1618740s7J = (C1618740s7J) obj;
        return Intrinsics.areEqual(this.LIZ, c1618740s7J.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618740s7J.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618740s7J.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1618740s7J.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowGoodsDetailMp(lynxUrl=");
        sb.append(this.LIZ);
        sb.append(", webUrl=");
        sb.append(this.LIZIZ);
        sb.append(", productId=");
        sb.append(this.LIZJ);
        sb.append(", mpTd=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1618740s7J() {
        this(null, null, null, null);
    }

    public C1618740s7J(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
