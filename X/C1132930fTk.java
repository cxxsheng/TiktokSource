package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132930fTk {

    @SerializedName("template_title")
    public String LIZ;

    @SerializedName("combine_texts")
    public final List<C1132940fTl> LIZIZ;

    @SerializedName("font_size")
    public final Integer LIZJ;

    @SerializedName("color")
    public final String LIZLLL;

    @SerializedName("need_bold")
    public final boolean LJ;

    @SerializedName("pendant_icon")
    public final DylitePendantIcon LJFF;

    @SerializedName("font_name")
    public final String LJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJII;

    @SerializedName("text_type")
    public final String LJIIIIZZ;

    @SerializedName("scroll_numbers")
    public final C1133040fTv LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132930fTk)) {
            return false;
        }
        C1132930fTk c1132930fTk = (C1132930fTk) obj;
        return Intrinsics.areEqual(this.LIZ, c1132930fTk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1132930fTk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1132930fTk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1132930fTk.LIZLLL) && this.LJ == c1132930fTk.LJ && Intrinsics.areEqual(this.LJFF, c1132930fTk.LJFF) && Intrinsics.areEqual(this.LJI, c1132930fTk.LJI) && Intrinsics.areEqual(this.LJII, c1132930fTk.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1132930fTk.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1132930fTk.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C1132940fTl> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        DylitePendantIcon dylitePendantIcon = this.LJFF;
        int iHashCode5 = (iHashCode4 + (dylitePendantIcon == null ? 0 : dylitePendantIcon.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C1133040fTv c1133040fTv = this.LJIIIZ;
        return iHashCode8 + (c1133040fTv != null ? c1133040fTv.hashCode() : 0);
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
        sb.append(", needBold=");
        sb.append(this.LJ);
        sb.append(", pendantIcon=");
        sb.append(this.LJFF);
        sb.append(", font=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(", textType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", scrollNumber=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final DylitePendantIcon LJFF() {
        return this.LJFF;
    }

    public final C1133040fTv LJI() {
        return this.LJIIIZ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final List<C1132940fTl> LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final String LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public C1132930fTk() {
        this(null, null, null, null, false, null, null, null, null, null);
    }

    public C1132930fTk(String str, List<C1132940fTl> list, Integer num, String str2, boolean z, DylitePendantIcon dylitePendantIcon, String str3, String str4, String str5, C1133040fTv c1133040fTv) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = num;
        this.LIZLLL = str2;
        this.LJ = z;
        this.LJFF = dylitePendantIcon;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = c1133040fTv;
    }
}
