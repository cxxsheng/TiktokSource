package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VJ3, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VJ3 {

    @SerializedName("head_url")
    public final String LIZ;

    @SerializedName("head_url_pad_vertical")
    public final String LIZIZ;

    @SerializedName("head_url_pad_horizontal")
    public final String LIZJ;

    @SerializedName("bg_url")
    public final String LIZLLL;

    @SerializedName("bg_url_pad_vertical")
    public final String LJ;

    @SerializedName("bg_url_pad_horizontal")
    public final String LJFF;

    @SerializedName("header_area_color")
    public final String LJI;

    @SerializedName("tag_text_color")
    public final String LJII;

    @SerializedName("tag_bg_color")
    public final String LJIIIIZZ;

    @SerializedName("status_bar_style")
    public final int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VJ3)) {
            return false;
        }
        C0VJ3 c0vj3 = (C0VJ3) obj;
        return Intrinsics.areEqual(this.LIZ, c0vj3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vj3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vj3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vj3.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vj3.LJ) && Intrinsics.areEqual(this.LJFF, c0vj3.LJFF) && Intrinsics.areEqual(this.LJI, c0vj3.LJI) && Intrinsics.areEqual(this.LJII, c0vj3.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0vj3.LJIIIIZZ) && this.LJIIIZ == c0vj3.LJIIIZ;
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
        return ((iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullScreenResBean(headUrl=");
        sb.append(this.LIZ);
        sb.append(", headUrlPadVertical=");
        sb.append(this.LIZIZ);
        sb.append(", headUrlPadHorizontal=");
        sb.append(this.LIZJ);
        sb.append(", bgUrl=");
        sb.append(this.LIZLLL);
        sb.append(", bgUrlPadVertical=");
        sb.append(this.LJ);
        sb.append(", bgUrlPadHorizontal=");
        sb.append(this.LJFF);
        sb.append(", headerAreaColor=");
        sb.append(this.LJI);
        sb.append(", tagTextColor=");
        sb.append(this.LJII);
        sb.append(", tagBgColor=");
        sb.append(this.LJIIIIZZ);
        sb.append(", statusBarStyle=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LJIIIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIZ() {
        return this.LJII;
    }

    public C0VJ3() {
        this("", "", "", "", "", "", "", "", "", 1);
    }

    public C0VJ3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = i;
    }
}
