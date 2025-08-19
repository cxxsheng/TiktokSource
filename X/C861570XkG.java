package X;

import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861570XkG {
    public SearchCardParams.EnterDetailMethod LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public Integer LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public Integer LJIIJJI;
    public final Map<String, ? extends Object> LJIIL;
    public int LJIILIIL;
    public Aweme LJIILJJIL;
    public String LJIILL;

    public C861570XkG() {
        this(null, 65535);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C861570XkG)) {
            return false;
        }
        C861570XkG c861570XkG = (C861570XkG) obj;
        return this.LIZ == c861570XkG.LIZ && this.LIZIZ == c861570XkG.LIZIZ && this.LIZJ == c861570XkG.LIZJ && this.LIZLLL == c861570XkG.LIZLLL && this.LJ == c861570XkG.LJ && this.LJFF == c861570XkG.LJFF && this.LJI == c861570XkG.LJI && this.LJII == c861570XkG.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c861570XkG.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c861570XkG.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c861570XkG.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c861570XkG.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c861570XkG.LJIIL) && this.LJIILIIL == c861570XkG.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c861570XkG.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c861570XkG.LJIILL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJIIJJI;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map<String, ? extends Object> map = this.LJIIL;
        int iHashCode6 = (((iHashCode5 + (map == null ? 0 : map.hashCode())) * 31) + this.LJIILIIL) * 31;
        Aweme aweme = this.LJIILJJIL;
        int iHashCode7 = (iHashCode6 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str3 = this.LJIILL;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "EnterDetailParam(clickEnterMethod=" + this.LIZ + ", isLongDesc=" + this.LIZIZ + ", showVideoCommentInnerStyle=" + this.LIZJ + ", showVisualSpeechStyle=" + this.LIZLLL + ", autoOpenVideoSummaryPanel=" + this.LJ + ", autoOpenVideoAiDescPanel=" + this.LJFF + ", showChapterPanel=" + this.LJI + ", autoOpenAiRefinePanel=" + this.LJII + ", showPanelTab=" + this.LJIIIIZZ + ", commentId=" + this.LJIIIZ + ", commentEnterMethod=" + this.LJIIJ + ", outPhotoPosition=" + this.LJIIJJI + ", extraParams=" + this.LJIIL + ", clickType=" + this.LJIILIIL + ", enterAweme=" + this.LJIILJJIL + ", autoAbstractPanelEnterFrom=" + this.LJIILL + ')';
    }

    public final void LIZ(SearchCardParams.EnterDetailMethod enterDetailMethod) {
        Intrinsics.checkNotNullParameter(enterDetailMethod, "<set-?>");
        this.LIZ = enterDetailMethod;
    }

    public C861570XkG(Map map, int i) {
        SearchCardParams.EnterDetailMethod clickEnterMethod;
        if ((i & 1) != 0) {
            clickEnterMethod = SearchCardParams.EnterDetailMethod.VIDEO_INFO;
        } else {
            clickEnterMethod = null;
        }
        map = (i & 4096) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(clickEnterMethod, "clickEnterMethod");
        this.LIZ = clickEnterMethod;
        this.LIZIZ = false;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = map;
        this.LJIILIIL = 0;
        this.LJIILJJIL = null;
        this.LJIILL = null;
    }
}
