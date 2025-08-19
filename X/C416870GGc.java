package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416870GGc {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("preview_addr")
    public final UrlStruct LIZIZ;

    @SerializedName("state")
    public final Integer LIZJ;

    @SerializedName("estimateWaitTime")
    public final Long LIZLLL;

    @SerializedName("wait_time_tip")
    public final String LJ;

    @SerializedName("cover")
    public final UrlStruct LJFF;

    @SerializedName("media_type")
    public final Integer LJI;

    @SerializedName("raw_media_list")
    public final List<C0GGZ> LJII;

    @SerializedName("media_list")
    public final List<UrlStruct> LJIIIIZZ;

    @SerializedName("sticker_id")
    public final String LJIIIZ;

    @SerializedName("effect_extra")
    public final String LJIIJ;

    @SerializedName("in_progress")
    public final boolean LJIIJJI;

    @SerializedName("retry_detail")
    public final AigcRetryDetail LJIIL;

    @SerializedName("retry_info")
    public final AigcRetryInfo LJIILIIL;

    @SerializedName("code_info")
    public final AigcTaskCodeInfo LJIILJJIL;

    @SerializedName("create_time")
    public final Long LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416870GGc)) {
            return false;
        }
        C416870GGc c416870GGc = (C416870GGc) obj;
        return Intrinsics.areEqual(this.LIZ, c416870GGc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c416870GGc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c416870GGc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c416870GGc.LIZLLL) && Intrinsics.areEqual(this.LJ, c416870GGc.LJ) && Intrinsics.areEqual(this.LJFF, c416870GGc.LJFF) && Intrinsics.areEqual(this.LJI, c416870GGc.LJI) && Intrinsics.areEqual(this.LJII, c416870GGc.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c416870GGc.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c416870GGc.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c416870GGc.LJIIJ) && this.LJIIJJI == c416870GGc.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c416870GGc.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c416870GGc.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c416870GGc.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c416870GGc.LJIILL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlStruct urlStruct = this.LIZIZ;
        int iHashCode2 = (iHashCode + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlStruct urlStruct2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C0GGZ> list = this.LJII;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        List<UrlStruct> list2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIJ;
        int iHashCode11 = (((iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        AigcRetryDetail aigcRetryDetail = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (aigcRetryDetail == null ? 0 : aigcRetryDetail.hashCode())) * 31;
        AigcRetryInfo aigcRetryInfo = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (aigcRetryInfo == null ? 0 : aigcRetryInfo.hashCode())) * 31;
        AigcTaskCodeInfo aigcTaskCodeInfo = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (aigcTaskCodeInfo == null ? 0 : aigcTaskCodeInfo.hashCode())) * 31;
        Long l2 = this.LJIILL;
        return iHashCode14 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "AICreationQueueStruct(taskId=" + this.LIZ + ", imageUrl=" + this.LIZIZ + ", state=" + this.LIZJ + ", estimateWaitTime=" + this.LIZLLL + ", waitTimeTip=" + this.LJ + ", cover=" + this.LJFF + ", mediaType=" + this.LJI + ", mediaList=" + this.LJII + ", multiMediaList=" + this.LJIIIIZZ + ", stickerId=" + this.LJIIIZ + ", effectExtra=" + this.LJIIJ + ", serverKeyNodeWithInProgress=" + this.LJIIJJI + ", retryDetail=" + this.LJIIL + ", retryInfo=" + this.LJIILIIL + ", codeInfo=" + this.LJIILJJIL + ", createTimeInSeconds=" + this.LJIILL + ')';
    }

    public final AigcTaskCodeInfo LIZ() {
        return this.LJIILJJIL;
    }

    public final UrlStruct LIZIZ() {
        return this.LJFF;
    }

    public final Long LIZJ() {
        return this.LJIILL;
    }

    public final String LIZLLL() {
        return this.LJIIJ;
    }

    public final Long LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LJIIJJI;
    }

    public final List<UrlStruct> LJI() {
        return this.LJIIIIZZ;
    }

    public final Integer LJII() {
        return this.LJI;
    }

    public final UrlStruct LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final List<C0GGZ> LJIIIZ() {
        return this.LJII;
    }

    public final AigcRetryDetail LJIIJ() {
        return this.LJIIL;
    }

    public final AigcRetryInfo LJIIJJI() {
        return this.LJIILIIL;
    }

    public final Integer LJIIL() {
        return this.LIZJ;
    }

    public final String LJIILIIL() {
        return this.LJIIIZ;
    }

    public final String LJIILJJIL() {
        return this.LIZ;
    }

    public final String LJIILL() {
        return this.LJ;
    }

    public C416870GGc() {
        this((String) null, (UrlStruct) null, (Integer) null, (Long) null, (String) null, (UrlStruct) null, (Integer) null, (List<C0GGZ>) null, (List<UrlStruct>) null, (String) null, (String) null, false, (AigcRetryDetail) null, (AigcRetryInfo) null, (AigcTaskCodeInfo) null, (Long) null);
    }

    public C416870GGc(String str, UrlStruct urlStruct, Integer num, Long l, String str2, UrlStruct urlStruct2, Integer num2, List<C0GGZ> list, List<UrlStruct> list2, String str3, String str4, boolean z, AigcRetryDetail aigcRetryDetail, AigcRetryInfo aigcRetryInfo, AigcTaskCodeInfo aigcTaskCodeInfo, Long l2) {
        this.LIZ = str;
        this.LIZIZ = urlStruct;
        this.LIZJ = num;
        this.LIZLLL = l;
        this.LJ = str2;
        this.LJFF = urlStruct2;
        this.LJI = num2;
        this.LJII = list;
        this.LJIIIIZZ = list2;
        this.LJIIIZ = str3;
        this.LJIIJ = str4;
        this.LJIIJJI = z;
        this.LJIIL = aigcRetryDetail;
        this.LJIILIIL = aigcRetryInfo;
        this.LJIILJJIL = aigcTaskCodeInfo;
        this.LJIILL = l2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C416870GGc(String str, UrlModel urlModel, Integer num, Long l, UrlModel urlModel2, Integer num2, List<C0GGZ> list, String str2, String str3, List<? extends UrlModel> list2, String str4, Boolean bool, AigcRetryDetail aigcRetryDetail, AigcRetryInfo aigcRetryInfo, AigcTaskCodeInfo aigcTaskCodeInfo, Long l2) {
        UrlStruct urlStructLIZJ;
        UrlStruct urlStructLIZJ2;
        boolean zBooleanValue;
        if (urlModel != null) {
            urlStructLIZJ = C416970GGm.LIZJ(urlModel);
        } else {
            urlStructLIZJ = null;
        }
        if (urlModel2 != null) {
            urlStructLIZJ2 = C416970GGm.LIZJ(urlModel2);
        } else {
            urlStructLIZJ2 = null;
        }
        List<UrlStruct> listLIZLLL = list2 != null ? C416970GGm.LIZLLL(list2) : null;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this(str, urlStructLIZJ, num, l, str2, urlStructLIZJ2, num2, list, listLIZLLL, str3, str4, zBooleanValue, aigcRetryDetail, aigcRetryInfo, aigcTaskCodeInfo, l2);
    }
}
