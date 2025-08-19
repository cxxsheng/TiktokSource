package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wG1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777900wG1 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("text_color")
    public final String LIZIZ;

    @SerializedName("uri")
    public final String LIZJ;

    @SerializedName("arrow_uri")
    public final String LIZLLL;

    @SerializedName("height")
    public final Integer LJ;

    @SerializedName("width")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1777900wG1)) {
            return false;
        }
        C1777900wG1 c1777900wG1 = (C1777900wG1) obj;
        return Intrinsics.areEqual(this.LIZ, c1777900wG1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1777900wG1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1777900wG1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1777900wG1.LIZLLL) && Intrinsics.areEqual(this.LJ, c1777900wG1.LJ) && Intrinsics.areEqual(this.LJFF, c1777900wG1.LJFF);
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
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconInfo(text=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", uri=");
        sb.append(this.LIZJ);
        sb.append(", arrowUri=");
        sb.append(this.LIZLLL);
        sb.append(", height=");
        sb.append(this.LJ);
        sb.append(", width=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C1777900wG1() {
        this(null, null, null, null, null, null);
    }

    public C1777900wG1(String str, String str2, String str3, String str4, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
        this.LJFF = num2;
    }
}
