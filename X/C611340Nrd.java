package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nrd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611340Nrd {

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final C611330Nrc LIZ;

    @SerializedName("product")
    public final C609050Nnw LIZIZ;

    @SerializedName("aweme")
    public final String LIZJ;

    @SerializedName("show_product_detail")
    public final Boolean LIZLLL;

    @SerializedName("is_continue_play")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C611340Nrd)) {
            return false;
        }
        C611340Nrd c611340Nrd = (C611340Nrd) obj;
        return Intrinsics.areEqual(this.LIZ, c611340Nrd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c611340Nrd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c611340Nrd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c611340Nrd.LIZLLL) && Intrinsics.areEqual(this.LJ, c611340Nrd.LJ);
    }

    public final int hashCode() {
        C611330Nrc c611330Nrc = this.LIZ;
        int iHashCode = (c611330Nrc == null ? 0 : c611330Nrc.hashCode()) * 31;
        C609050Nnw c609050Nnw = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c609050Nnw == null ? 0 : c609050Nnw.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHangingProductVideoDTO(video=");
        sb.append(this.LIZ);
        sb.append(", product=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(", showProductDetail=");
        sb.append(this.LIZLLL);
        sb.append(", continuePlay=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final C609050Nnw LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final C611330Nrc LJ() {
        return this.LIZ;
    }

    public C611340Nrd(C611330Nrc c611330Nrc, C609050Nnw c609050Nnw, String str, Boolean bool, Boolean bool2) {
        this.LIZ = c611330Nrc;
        this.LIZIZ = c609050Nnw;
        this.LIZJ = str;
        this.LIZLLL = bool;
        this.LJ = bool2;
    }
}
