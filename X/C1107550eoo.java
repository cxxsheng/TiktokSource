package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eoo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107550eoo {

    @SerializedName("bubble_text")
    public final String LIZ;

    @SerializedName("bubble_title")
    public String LIZIZ;

    @SerializedName("bubble_subtitle")
    public final String LIZJ;

    @SerializedName("bubble_url")
    public final String LIZLLL;

    @SerializedName("bubble_show_seconds")
    public final int LJ;
    public final boolean LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1107550eoo)) {
            return false;
        }
        C1107550eoo c1107550eoo = (C1107550eoo) obj;
        return Intrinsics.areEqual(this.LIZ, c1107550eoo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1107550eoo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1107550eoo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1107550eoo.LIZLLL) && this.LJ == c1107550eoo.LJ && this.LJFF == c1107550eoo.LJFF && Intrinsics.areEqual(this.LJI, c1107550eoo.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str5 = this.LJI;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinBubbleData(bubbleText=");
        sb.append(this.LIZ);
        sb.append(", bubbleTitle=");
        sb.append(this.LIZIZ);
        sb.append(", bubbleSubTitle=");
        sb.append(this.LIZJ);
        sb.append(", bubbleUrl=");
        sb.append(this.LIZLLL);
        sb.append(", bubbleShowSeconds=");
        sb.append(this.LJ);
        sb.append(", isEdgeBubble=");
        sb.append(this.LJFF);
        sb.append(", edgeBubbleType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public C1107550eoo() {
        this("", "", "", "", 0, false, "");
    }

    public static C1107550eoo LIZ(C1107550eoo c1107550eoo, String str) {
        String str2 = c1107550eoo.LIZ;
        String str3 = c1107550eoo.LIZIZ;
        String str4 = c1107550eoo.LIZLLL;
        int i = c1107550eoo.LJ;
        boolean z = c1107550eoo.LJFF;
        String str5 = c1107550eoo.LJI;
        c1107550eoo.getClass();
        return new C1107550eoo(str2, str3, str, str4, i, z, str5);
    }

    public C1107550eoo(String str, String str2, String str3, String str4, int i, boolean z, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = z;
        this.LJI = str5;
    }
}
