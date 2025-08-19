package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11kU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19630711kU {

    @SerializedName("text_color")
    public final String LIZ;

    @SerializedName("background_color")
    public final String LIZIZ;

    @SerializedName("icon_url")
    public final String LIZJ;

    @SerializedName("play_subtitle_text_color")
    public final String LIZLLL;

    @SerializedName("play_subtitle_webp")
    public final String LJ;

    @SerializedName("download_while_play_title")
    public final String LJFF;

    @SerializedName("map_play_small_button_text")
    public final String LJI;

    @SerializedName("map_play_big_button_text")
    public final String LJII;

    @SerializedName("half_style")
    public final C1902550zV4 LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19630711kU)) {
            return false;
        }
        C19630711kU c19630711kU = (C19630711kU) obj;
        return Intrinsics.areEqual(this.LIZ, c19630711kU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19630711kU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19630711kU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19630711kU.LIZLLL) && Intrinsics.areEqual(this.LJ, c19630711kU.LJ) && Intrinsics.areEqual(this.LJFF, c19630711kU.LJFF) && Intrinsics.areEqual(this.LJI, c19630711kU.LJI) && Intrinsics.areEqual(this.LJII, c19630711kU.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19630711kU.LJIIIIZZ);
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
        C1902550zV4 c1902550zV4 = this.LJIIIIZZ;
        return iHashCode8 + (c1902550zV4 != null ? c1902550zV4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudPlayButtonUIStyle(textColor=");
        sb.append(this.LIZ);
        sb.append(", backGroundColor=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(", immediatelyPlaySubTextColor=");
        sb.append(this.LIZLLL);
        sb.append(", immediatelyPlaySubWbp=");
        sb.append(this.LJ);
        sb.append(", downloadWhilePlayText=");
        sb.append(this.LJFF);
        sb.append(", smallButtonText=");
        sb.append(this.LJI);
        sb.append(", bigButtonText=");
        sb.append(this.LJII);
        sb.append(", halfStyle=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final C1902550zV4 LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public C19630711kU() {
        this(null, null, null, null, null, null, null, null, new C1902550zV4("#FE2C55FF", "#FFEEF1FF"));
    }

    public C19630711kU(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, C1902550zV4 c1902550zV4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = c1902550zV4;
    }
}
