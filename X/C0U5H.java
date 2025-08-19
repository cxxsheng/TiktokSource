package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U5H, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U5H {

    @SerializedName("template_id")
    public final Long LIZ;

    @SerializedName("appId")
    public final Integer LIZIZ;

    @SerializedName("region_key")
    public final String LIZJ;

    @SerializedName("media_id")
    public final Long LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    @SerializedName("desc")
    public final String LJFF;

    @SerializedName("width")
    public final Integer LJI;

    @SerializedName("height")
    public final Integer LJII;

    @SerializedName("cover")
    public final C1342140kvB LJIIIIZZ;

    @SerializedName("template_uri")
    public final String LJIIIZ;

    @SerializedName("md5")
    public final String LJIIJ;

    @SerializedName("status")
    public final Integer LJIIJJI;

    @SerializedName("image_template_ext")
    public final C770890U5s LJIIL;

    @SerializedName("category")
    public final Integer LJIILIIL;

    @SerializedName("template_tag")
    public final String LJIILJJIL;

    @SerializedName("ban_reason")
    public final String LJIILL;

    @SerializedName("count")
    public final Long LJIILLIIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U5H)) {
            return false;
        }
        C0U5H c0u5h = (C0U5H) obj;
        return Intrinsics.areEqual(this.LIZ, c0u5h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0u5h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0u5h.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0u5h.LIZLLL) && Intrinsics.areEqual(this.LJ, c0u5h.LJ) && Intrinsics.areEqual(this.LJFF, c0u5h.LJFF) && Intrinsics.areEqual(this.LJI, c0u5h.LJI) && Intrinsics.areEqual(this.LJII, c0u5h.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0u5h.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0u5h.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0u5h.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0u5h.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0u5h.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0u5h.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0u5h.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0u5h.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c0u5h.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c0u5h.LJIIZILJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C1342140kvB c1342140kvB = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c1342140kvB == null ? 0 : c1342140kvB.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num4 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        C770890U5s c770890U5s = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (c770890U5s == null ? 0 : c770890U5s.hashCode())) * 31;
        Integer num5 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str6 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l3 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str8 = this.LJIIZILJ;
        return iHashCode17 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "ImageTemplateResponseItem(id=" + this.LIZ + ", appId=" + this.LIZIZ + ", region_key=" + this.LIZJ + ", media_id=" + this.LIZLLL + ", title=" + this.LJ + ", desc=" + this.LJFF + ", width=" + this.LJI + ", height=" + this.LJII + ", cover=" + this.LJIIIIZZ + ", template_uri=" + this.LJIIIZ + ", md5=" + this.LJIIJ + ", status=" + this.LJIIJJI + ", image_template_ext=" + this.LJIIL + ", category=" + this.LJIILIIL + ", template_tag=" + this.LJIILJJIL + ", ban_reason=" + this.LJIILL + ", count=" + this.LJIILLIIL + ", extra=" + this.LJIIZILJ + ')';
    }

    public final Long LIZ() {
        return this.LJIILLIIL;
    }

    public final C1342140kvB LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final C770890U5s LIZJ() {
        return this.LJIIL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public C0U5H() {
        this(-1L, -1, "", -1L, "not_set", "not_set", -1, -1, null, "not_set", "not_set", null, null, null, "not_set", "not_set", 0L, "not_set");
    }

    public C0U5H(Long l, Integer num, String str, Long l2, String str2, String str3, Integer num2, Integer num3, C1342140kvB c1342140kvB, String str4, String str5, Integer num4, C770890U5s c770890U5s, Integer num5, String str6, String str7, Long l3, String str8) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = l2;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = num2;
        this.LJII = num3;
        this.LJIIIIZZ = c1342140kvB;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
        this.LJIIJJI = num4;
        this.LJIIL = c770890U5s;
        this.LJIILIIL = num5;
        this.LJIILJJIL = str6;
        this.LJIILL = str7;
        this.LJIILLIIL = l3;
        this.LJIIZILJ = str8;
    }
}
