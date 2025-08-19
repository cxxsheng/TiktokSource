package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.GeneralNoticeUpdateType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1561, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1561 {

    @SerializedName("group")
    public int LIZ;

    @SerializedName("notice_list_v2")
    public List<? extends BaseNotice> LIZIZ;

    @SerializedName("name")
    public String LIZJ;

    @SerializedName("image_url")
    public UrlModel LIZLLL;

    @SerializedName("label_text")
    public String LJ;

    @SerializedName("jump_schema")
    public String LJFF;

    @SerializedName("update_type")
    public int LJI;

    @SerializedName("need_async")
    public boolean LJII;

    @SerializedName("pinned")
    public Integer LJIIIIZZ;

    @SerializedName("can_disturb")
    public Integer LJIIIZ;

    @SerializedName("disturb")
    public Integer LJIIJ;

    @SerializedName("is_foldable")
    public int LJIIJJI;

    @SerializedName("deleted_time")
    public long LJIIL;

    @SerializedName("hidden_time")
    public long LJIILIIL;

    @SerializedName("subsets")
    public List<C033G> LJIILJJIL;

    @SerializedName("group_kind")
    public int LJIILL;

    @SerializedName("del_notice_text")
    public String LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1561)) {
            return false;
        }
        AnonymousClass1561 anonymousClass1561 = (AnonymousClass1561) obj;
        return this.LIZ == anonymousClass1561.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass1561.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1561.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1561.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1561.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass1561.LJFF) && this.LJI == anonymousClass1561.LJI && this.LJII == anonymousClass1561.LJII && Intrinsics.areEqual(this.LJIIIIZZ, anonymousClass1561.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, anonymousClass1561.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, anonymousClass1561.LJIIJ) && this.LJIIJJI == anonymousClass1561.LJIIJJI && this.LJIIL == anonymousClass1561.LJIIL && this.LJIILIIL == anonymousClass1561.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, anonymousClass1561.LJIILJJIL) && this.LJIILL == anonymousClass1561.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, anonymousClass1561.LJIILLIIL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<? extends BaseNotice> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJIIJ;
        int iHashCode8 = (((iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.LJIIJJI) * 31;
        long j = this.LJIIL;
        int i2 = (iHashCode8 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJIILIIL;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<C033G> list2 = this.LJIILJJIL;
        int iHashCode9 = (((i3 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.LJIILL) * 31;
        String str4 = this.LJIILLIIL;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "NoticeListStruct(group=" + this.LIZ + ", noticeList=" + this.LIZIZ + ", name=" + this.LIZJ + ", iconUrl=" + this.LIZLLL + ", labelText=" + this.LJ + ", jumpSchema=" + this.LJFF + ", updateType=" + this.LJI + ", needAsync=" + this.LJII + ", pinned=" + this.LJIIIIZZ + ", canSetDnd=" + this.LJIIIZ + ", doNotDisturb=" + this.LJIIJ + ", foldType=" + this.LJIIJJI + ", deletedTime=" + this.LJIIL + ", hiddenTime=" + this.LJIILIIL + ", subListStruct=" + this.LJIILJJIL + ", groupKind=" + this.LJIILL + ", deleteNoticeText=" + this.LJIILLIIL + ')';
    }

    public final Integer LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJIILLIIL;
    }

    public final Integer LIZJ() {
        return this.LJIIJ;
    }

    public final int LIZLLL() {
        return this.LJIIJJI;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LJIILL;
    }

    public final long LJI() {
        return this.LJIILIIL;
    }

    public final UrlModel LJII() {
        return this.LIZLLL;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final String LJIIIZ() {
        return this.LJ;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    public final boolean LJIIJJI() {
        return this.LJII;
    }

    public final List<BaseNotice> LJIIL() {
        return this.LIZIZ;
    }

    public final Integer LJIILIIL() {
        return this.LJIIIIZZ;
    }

    public final List<C033G> LJIILJJIL() {
        return this.LJIILJJIL;
    }

    public final int LJIILL() {
        return this.LJI;
    }

    public AnonymousClass1561() {
        this(0, null, "", null, null, "", GeneralNoticeUpdateType.UPDATE.getValue(), false, 0, 0, 0, 0, 0L, 0L, null, 0, null);
    }

    public final void LJIILLIIL(Integer num) {
        this.LJIIJ = num;
    }

    public final void LJIIZILJ(int i) {
        this.LIZ = i;
    }

    public final void LJIJ(UrlModel urlModel) {
        this.LIZLLL = urlModel;
    }

    public final void LJIJI(String str) {
        this.LJFF = str;
    }

    public final void LJIJJ(String str) {
        this.LIZJ = str;
    }

    public final void LJIJJLI(List<? extends BaseNotice> list) {
        this.LIZIZ = list;
    }

    public final void LJIL(Integer num) {
        this.LJIIIIZZ = num;
    }

    public final void LJJ(int i) {
        this.LJI = i;
    }

    public AnonymousClass1561(int i, List<? extends BaseNotice> list, String str, UrlModel urlModel, String str2, String str3, int i2, boolean z, Integer num, Integer num2, Integer num3, int i3, long j, long j2, List<C033G> list2, int i4, String str4) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = str;
        this.LIZLLL = urlModel;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = i2;
        this.LJII = z;
        this.LJIIIIZZ = num;
        this.LJIIIZ = num2;
        this.LJIIJ = num3;
        this.LJIIJJI = i3;
        this.LJIIL = j;
        this.LJIILIIL = j2;
        this.LJIILJJIL = list2;
        this.LJIILL = i4;
        this.LJIILLIIL = str4;
    }
}
