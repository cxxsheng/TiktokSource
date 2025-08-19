package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fW5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134380fW5 {

    @SerializedName("template_title")
    public String LIZ;

    @SerializedName("combine_texts")
    public List<C1134410fW8> LIZIZ;

    @SerializedName("font_size")
    public Integer LIZJ;

    @SerializedName("color")
    public String LIZLLL;

    @SerializedName("color_list")
    public final List<String> LJ;

    @SerializedName("need_bold")
    public Boolean LJFF;

    @SerializedName("pendant_icon")
    public final C1126860fJx LJI;

    @SerializedName("font_name")
    public final String LJII;

    @SerializedName("text_type")
    public final String LJIIIIZZ;

    @SerializedName("scroll_number")
    public C1133090fU0 LJIIIZ;

    @SerializedName("count_down")
    public C780390Ucc LJIIJ;

    @SerializedName("stroke_width")
    public Float LJIIJJI;

    @SerializedName("stroke_color")
    public Integer LJIIL;

    @SerializedName("visible")
    public boolean LJIILIIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIILJJIL;

    public final void LJIJI() {
        this.LIZIZ = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134380fW5)) {
            return false;
        }
        C1134380fW5 c1134380fW5 = (C1134380fW5) obj;
        return Intrinsics.areEqual(this.LIZ, c1134380fW5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134380fW5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1134380fW5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1134380fW5.LIZLLL) && Intrinsics.areEqual(this.LJ, c1134380fW5.LJ) && Intrinsics.areEqual(this.LJFF, c1134380fW5.LJFF) && Intrinsics.areEqual(this.LJI, c1134380fW5.LJI) && Intrinsics.areEqual(this.LJII, c1134380fW5.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1134380fW5.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1134380fW5.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1134380fW5.LJIIJ) && Intrinsics.areEqual((Object) this.LJIIJJI, (Object) c1134380fW5.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1134380fW5.LJIIL) && this.LJIILIIL == c1134380fW5.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c1134380fW5.LJIILJJIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C1134410fW8> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        C1126860fJx c1126860fJx = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1126860fJx == null ? 0 : c1126860fJx.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1133090fU0 c1133090fU0 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c1133090fU0 == null ? 0 : c1133090fU0.hashCode())) * 31;
        C780390Ucc c780390Ucc = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (c780390Ucc == null ? 0 : c780390Ucc.hashCode())) * 31;
        Float f = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num2 = this.LJIIL;
        int iHashCode13 = (((iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31;
        String str5 = this.LJIILJJIL;
        return iHashCode13 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public final C780390Ucc LIZJ() {
        return this.LJIIJ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final Integer LJ() {
        return this.LIZJ;
    }

    public final Boolean LJFF() {
        return this.LJFF;
    }

    public final C1126860fJx LJI() {
        return this.LJI;
    }

    public final C1133090fU0 LJII() {
        return this.LJIIIZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIL;
    }

    public final Float LJIIIZ() {
        return this.LJIIJJI;
    }

    public final String LJIIJ() {
        return this.LIZ;
    }

    public final List<C1134410fW8> LJIIJJI() {
        return this.LIZIZ;
    }

    public final boolean LJIIL() {
        return this.LJIILIIL;
    }

    public C1134380fW5() {
        this(null, null, null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DescTemplate(templateTitle=");
        sb.append(this.LIZ);
        sb.append(", textList=");
        sb.append(this.LIZIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZJ);
        sb.append(", color=");
        sb.append(this.LIZLLL);
        sb.append(", colorList=");
        sb.append(this.LJ);
        sb.append(", needBold=");
        sb.append(this.LJFF);
        sb.append(", pendantIcon=");
        sb.append(this.LJI);
        sb.append(", font=");
        sb.append(this.LJII);
        sb.append(", scrollNumberData=");
        sb.append(this.LJIIIZ);
        sb.append(", extra=");
        sb.append(this.LJIILJJIL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJIILIIL(String str) {
        this.LIZLLL = str;
    }

    public final void LJIILJJIL(C780390Ucc c780390Ucc) {
        this.LJIIJ = c780390Ucc;
    }

    public final void LJIILL(Integer num) {
        this.LIZJ = num;
    }

    public final void LJIILLIIL(Boolean bool) {
        this.LJFF = bool;
    }

    public final void LJIIZILJ(C1133090fU0 c1133090fU0) {
        this.LJIIIZ = c1133090fU0;
    }

    public final void LJIJ(String str) {
        this.LIZ = str;
    }

    public C1134380fW5(String str, List<C1134410fW8> list, Integer num, String str2, List<String> list2, Boolean bool, C1126860fJx c1126860fJx, String str3, String str4, C1133090fU0 c1133090fU0, C780390Ucc c780390Ucc, Float f, Integer num2, boolean z, String str5) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = num;
        this.LIZLLL = str2;
        this.LJ = list2;
        this.LJFF = bool;
        this.LJI = c1126860fJx;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = c1133090fU0;
        this.LJIIJ = c780390Ucc;
        this.LJIIJJI = f;
        this.LJIIL = num2;
        this.LJIILIIL = z;
        this.LJIILJJIL = str5;
    }
}
