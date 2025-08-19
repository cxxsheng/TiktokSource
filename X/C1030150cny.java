package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030150cny {

    @SerializedName("pic_text")
    public final String LIZ;

    @SerializedName("discount_labels")
    public final List<C01Y9> LIZIZ;

    @SerializedName("price_label")
    public final String LIZJ;

    @SerializedName("price_suffix")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1030150cny)) {
            return false;
        }
        C1030150cny c1030150cny = (C1030150cny) obj;
        return Intrinsics.areEqual(this.LIZ, c1030150cny.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1030150cny.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1030150cny.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1030150cny.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C01Y9> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiProCardContent(picText=");
        sb.append(this.LIZ);
        sb.append(", discountLabels=");
        sb.append(this.LIZIZ);
        sb.append(", priceLabel=");
        sb.append(this.LIZJ);
        sb.append(", priceSuffix=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C01Y9> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1030150cny() {
        this(null, null, null, null);
    }

    public C1030150cny(String str, List<C01Y9> list, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
