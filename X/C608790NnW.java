package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608790NnW {

    @SerializedName("cover")
    public final ECUrlModel LIZ;

    @SerializedName("sub_icon")
    public final ECUrlModel LIZIZ;

    @SerializedName("createTime")
    public final Long LIZJ;

    @SerializedName("duration")
    public final Long LIZLLL;

    @SerializedName("sub_title")
    public final String LJ;

    @SerializedName("jump_url")
    public final String LJFF;

    @SerializedName("item_id")
    public final String LJI;

    @SerializedName("products")
    public final List<WindowV2ProductItemDTO> LJII;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final List<String> LJIIIIZZ;

    @SerializedName("buy_share_id")
    public final Integer LJIIIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJIIJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LJIIJJI;

    @SerializedName("video_id")
    public final Long LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C608790NnW)) {
            return false;
        }
        C608790NnW c608790NnW = (C608790NnW) obj;
        return Intrinsics.areEqual(this.LIZ, c608790NnW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c608790NnW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c608790NnW.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c608790NnW.LIZLLL) && Intrinsics.areEqual(this.LJ, c608790NnW.LJ) && Intrinsics.areEqual(this.LJFF, c608790NnW.LJFF) && Intrinsics.areEqual(this.LJI, c608790NnW.LJI) && Intrinsics.areEqual(this.LJII, c608790NnW.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c608790NnW.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c608790NnW.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c608790NnW.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c608790NnW.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c608790NnW.LJIIL);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        ECUrlModel eCUrlModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<WindowV2ProductItemDTO> list = this.LJII;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l3 = this.LJIIL;
        return iHashCode12 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        return "WindowVideoItemDTO(cover=" + this.LIZ + ", subIcon=" + this.LIZIZ + ", createTime=" + this.LIZJ + ", duration=" + this.LIZLLL + ", subTitle=" + this.LJ + ", jumpUrl=" + this.LJFF + ", videoId=" + this.LJI + ", products=" + this.LJII + ", descriptions=" + this.LJIIIIZZ + ", buyShareId=" + this.LJIIIZ + ", title=" + this.LJIIJ + ", content=" + this.LJIIJJI + ", jumpVideoId=" + this.LJIIL + ')';
    }

    public final ECUrlModel LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final Long LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final Long LJ() {
        return this.LJIIL;
    }

    public final List<WindowV2ProductItemDTO> LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LJIIJ;
    }

    public final String LJII() {
        return this.LJI;
    }

    public C608790NnW() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C608790NnW(ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, Long l, Long l2, String str, String str2, String str3, List<? extends WindowV2ProductItemDTO> list, List<String> list2, Integer num, String str4, String str5, Long l3) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = eCUrlModel2;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = list;
        this.LJIIIIZZ = list2;
        this.LJIIIZ = num;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
        this.LJIIL = l3;
    }
}
