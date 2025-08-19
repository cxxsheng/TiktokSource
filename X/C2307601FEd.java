package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307601FEd {

    @SerializedName("unselected_dark_lottie")
    public final String LIZ;

    @SerializedName("selected_dark_lottie")
    public final String LIZIZ;

    @SerializedName("unselected_light_lottie")
    public final String LIZJ;

    @SerializedName("selected_light_lottie")
    public final String LIZLLL;

    @SerializedName("indicator_dark_color")
    public final String LJ;

    @SerializedName("indicator_light_color")
    public final String LJFF;

    @SerializedName("width")
    public final int LJI;

    @SerializedName("margin_right")
    public final Integer LJII;

    @SerializedName("margin_left")
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2307601FEd)) {
            return false;
        }
        C2307601FEd c2307601FEd = (C2307601FEd) obj;
        return Intrinsics.areEqual(this.LIZ, c2307601FEd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2307601FEd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2307601FEd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2307601FEd.LIZLLL) && Intrinsics.areEqual(this.LJ, c2307601FEd.LJ) && Intrinsics.areEqual(this.LJFF, c2307601FEd.LJFF) && this.LJI == c2307601FEd.LJI && Intrinsics.areEqual(this.LJII, c2307601FEd.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2307601FEd.LJIIIIZZ);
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
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJI) * 31;
        Integer num = this.LJII;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLottieRes(unselectedDarkLottie=");
        sb.append(this.LIZ);
        sb.append(", selectedDarkLottie=");
        sb.append(this.LIZIZ);
        sb.append(", unselectedLightLottie=");
        sb.append(this.LIZJ);
        sb.append(", selectedLightLottie=");
        sb.append(this.LIZLLL);
        sb.append(", indicatorDarkColor=");
        sb.append(this.LJ);
        sb.append(", indicatorLightColor=");
        sb.append(this.LJFF);
        sb.append(", width=");
        sb.append(this.LJI);
        sb.append(", marginRight=");
        sb.append(this.LJII);
        sb.append(", marginLeft=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final Integer LIZJ() {
        return this.LJIIIIZZ;
    }

    public final Integer LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final int LJIIIIZZ() {
        return this.LJI;
    }

    public C2307601FEd() {
        this(null, null, null, null, null, null, 0, null, null);
    }

    public C2307601FEd(String str, String str2, String str3, String str4, String str5, String str6, int i, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = i;
        this.LJII = num;
        this.LJIIIIZZ = num2;
    }
}
