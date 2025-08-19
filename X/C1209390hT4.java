package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hT4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209390hT4 {

    @SerializedName("keyword")
    public String LIZ;

    @SerializedName("related_keyword")
    public String LIZIZ;

    @SerializedName("media_type")
    public int LIZJ;

    @SerializedName("dis_evaluation_info")
    public C962930b3Y LIZLLL;

    @SerializedName("highlight_title_info")
    public final C970040bF1 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209390hT4)) {
            return false;
        }
        C1209390hT4 c1209390hT4 = (C1209390hT4) obj;
        return Intrinsics.areEqual(this.LIZ, c1209390hT4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1209390hT4.LIZIZ) && this.LIZJ == c1209390hT4.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1209390hT4.LIZLLL) && Intrinsics.areEqual(this.LJ, c1209390hT4.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        C962930b3Y c962930b3Y = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c962930b3Y == null ? 0 : c962930b3Y.hashCode())) * 31;
        C970040bF1 c970040bF1 = this.LJ;
        return iHashCode3 + (c970040bF1 != null ? c970040bF1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RichMedia(keyword=");
        sb.append(this.LIZ);
        sb.append(", relatedKeyword=");
        sb.append(this.LIZIZ);
        sb.append(", mediaType=");
        sb.append(this.LIZJ);
        sb.append(", disEvaluationInfo=");
        sb.append(this.LIZLLL);
        sb.append(", highLightTitleInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C962930b3Y LIZ() {
        return this.LIZLLL;
    }

    public final C970040bF1 LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1209390hT4() {
        this(null, null, 0, null, null);
    }

    public C1209390hT4(String str, String str2, int i, C962930b3Y c962930b3Y, C970040bF1 c970040bF1) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = c962930b3Y;
        this.LJ = c970040bF1;
    }
}
