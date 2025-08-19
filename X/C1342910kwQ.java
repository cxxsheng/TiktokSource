package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342910kwQ {

    @SerializedName("large")
    public final String LIZ;

    @SerializedName("medium")
    public final String LIZIZ;

    @SerializedName("small")
    public final String LIZJ;

    @SerializedName("png_large")
    public final String LIZLLL;

    @SerializedName("png_medium")
    public final String LJ;

    @SerializedName("png_small")
    public final String LJFF;

    @SerializedName("url")
    public final String LJI;

    @SerializedName("width")
    public final String LJII;

    @SerializedName("height")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1342910kwQ)) {
            return false;
        }
        C1342910kwQ c1342910kwQ = (C1342910kwQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1342910kwQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1342910kwQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1342910kwQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1342910kwQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1342910kwQ.LJ) && Intrinsics.areEqual(this.LJFF, c1342910kwQ.LJFF) && Intrinsics.areEqual(this.LJI, c1342910kwQ.LJI) && Intrinsics.areEqual(this.LJII, c1342910kwQ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1342910kwQ.LJIIIIZZ);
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateCover(large=");
        sb.append(this.LIZ);
        sb.append(", medium=");
        sb.append(this.LIZIZ);
        sb.append(", small=");
        sb.append(this.LIZJ);
        sb.append(", pngLarge=");
        sb.append(this.LIZLLL);
        sb.append(", pngMedium=");
        sb.append(this.LJ);
        sb.append(", pngSmall=");
        sb.append(this.LJFF);
        sb.append(", url=");
        sb.append(this.LJI);
        sb.append(", width=");
        sb.append(this.LJII);
        sb.append(", height=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public C1342910kwQ() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C1342910kwQ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
    }
}
