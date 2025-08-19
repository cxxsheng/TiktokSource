package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1142230fik {

    @SerializedName("product_id")
    public final String LIZ;

    @SerializedName("img_url")
    public final String LIZIZ;

    @SerializedName("name")
    public final String LIZJ;

    @SerializedName("sign")
    public final String LIZLLL;

    @SerializedName("num")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1142230fik)) {
            return false;
        }
        C1142230fik c1142230fik = (C1142230fik) obj;
        return Intrinsics.areEqual(this.LIZ, c1142230fik.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1142230fik.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1142230fik.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1142230fik.LIZLLL) && Intrinsics.areEqual(this.LJ, c1142230fik.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcommerceCommodity(productId=");
        sb.append(this.LIZ);
        sb.append(", imgUrl=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", sign=");
        sb.append(this.LIZLLL);
        sb.append(", num=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public C1142230fik() {
        this(null, null, null, null, null);
    }

    public C1142230fik(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
