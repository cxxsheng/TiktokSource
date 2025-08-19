package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VJ4, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VJ4 {

    @SerializedName("head_url")
    public final String LIZ;

    @SerializedName("bg_url")
    public final String LIZIZ;

    @SerializedName("close_btn_color")
    public final String LIZJ;

    @SerializedName("guide_head_url")
    public final String LIZLLL;

    @SerializedName("guide_close_btn_color")
    public final String LJ;

    @SerializedName("tag_text_color")
    public final String LJFF;

    @SerializedName("tag_bg_color")
    public final String LJI;

    @SerializedName("pad_head_image_type")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VJ4)) {
            return false;
        }
        C0VJ4 c0vj4 = (C0VJ4) obj;
        return Intrinsics.areEqual(this.LIZ, c0vj4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vj4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vj4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vj4.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vj4.LJ) && Intrinsics.areEqual(this.LJFF, c0vj4.LJFF) && Intrinsics.areEqual(this.LJI, c0vj4.LJI) && Intrinsics.areEqual(this.LJII, c0vj4.LJII);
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
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfScreenResBean(headUrl=");
        sb.append(this.LIZ);
        sb.append(", bgUrl=");
        sb.append(this.LIZIZ);
        sb.append(", closeBtnColor=");
        sb.append(this.LIZJ);
        sb.append(", guideHeadUrl=");
        sb.append(this.LIZLLL);
        sb.append(", guideCloseBtnColor=");
        sb.append(this.LJ);
        sb.append(", tagTextColor=");
        sb.append(this.LJFF);
        sb.append(", tagBgColor=");
        sb.append(this.LJI);
        sb.append(", padHeadImageType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public C0VJ4() {
        this("", "", "", "", "", "", "", "");
    }

    public C0VJ4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
    }
}
