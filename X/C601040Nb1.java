package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601040Nb1 {

    @SerializedName("product_count_text")
    public final String LIZ;

    @SerializedName("product_covers")
    public final List<ECUrlModel> LIZIZ;

    @SerializedName("viewers")
    public final String LIZJ;

    @SerializedName("likes")
    public final String LIZLLL;

    @SerializedName("product_counts")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C601040Nb1)) {
            return false;
        }
        C601040Nb1 c601040Nb1 = (C601040Nb1) obj;
        return Intrinsics.areEqual(this.LIZ, c601040Nb1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c601040Nb1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c601040Nb1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c601040Nb1.LIZLLL) && Intrinsics.areEqual(this.LJ, c601040Nb1.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ECUrlModel> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowLiveProductDTO(productCountText=");
        sb.append(this.LIZ);
        sb.append(", productCovers=");
        sb.append(this.LIZIZ);
        sb.append(", viewers=");
        sb.append(this.LIZJ);
        sb.append(", likes=");
        sb.append(this.LIZLLL);
        sb.append(", productCounts=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final List<ECUrlModel> LIZIZ() {
        return this.LIZIZ;
    }

    public C601040Nb1() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C601040Nb1(String str, List<? extends ECUrlModel> list, String str2, String str3, Integer num) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num;
    }
}
