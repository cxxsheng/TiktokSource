package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118010f5g {

    @SerializedName("shortcut_type")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    @SerializedName("num")
    public final String LIZJ;

    @SerializedName("pic_url")
    public final String LIZLLL;

    @SerializedName("shortcut_name")
    public final String LJ;

    @SerializedName("tag_pic_light")
    public final String LJFF;

    @SerializedName("tag_pic_dark")
    public final String LJI;

    @SerializedName("font_color_light")
    public final String LJII;

    @SerializedName("font_color_dark")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1118010f5g)) {
            return false;
        }
        C1118010f5g c1118010f5g = (C1118010f5g) obj;
        return Intrinsics.areEqual(this.LIZ, c1118010f5g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1118010f5g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1118010f5g.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1118010f5g.LIZLLL) && Intrinsics.areEqual(this.LJ, c1118010f5g.LJ) && Intrinsics.areEqual(this.LJFF, c1118010f5g.LJFF) && Intrinsics.areEqual(this.LJI, c1118010f5g.LJI) && Intrinsics.areEqual(this.LJII, c1118010f5g.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1118010f5g.LJIIIIZZ);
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
        sb.append("Shortcut(shortcutType=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", num=");
        sb.append(this.LIZJ);
        sb.append(", picUrl=");
        sb.append(this.LIZLLL);
        sb.append(", shortcutName=");
        sb.append(this.LJ);
        sb.append(", tagPicLight=");
        sb.append(this.LJFF);
        sb.append(", tagPicDark=");
        sb.append(this.LJI);
        sb.append(", fontColorLight=");
        sb.append(this.LJII);
        sb.append(", fontColorDark=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1118010f5g() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C1118010f5g(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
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
