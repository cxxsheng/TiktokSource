package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IBaseGift;
import com.bytedance.android.livesdk.gift.model.IGiftTopic;
import com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo;
import com.bytedance.android.livesdk.gift.model.PageInfo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649700svF {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final IImageModel LJ;
    public final IImageModel LJFF;
    public final List<C1649710svG> LJI;
    public final PageInfo LJII;
    public List<Long> LJIIIIZZ;
    public final List<IBaseGift> LJIIIZ;
    public final List<IGiftTopic> LJIIJ;
    public final int LJIIJJI;
    public final List<IScrollPageNameInfo> LJIIL;
    public final Map<Integer, Long> LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1649700svF)) {
            return false;
        }
        C1649700svF c1649700svF = (C1649700svF) obj;
        return this.LIZ == c1649700svF.LIZ && Intrinsics.areEqual(this.LIZIZ, c1649700svF.LIZIZ) && this.LIZJ == c1649700svF.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1649700svF.LIZLLL) && Intrinsics.areEqual(this.LJ, c1649700svF.LJ) && Intrinsics.areEqual(this.LJFF, c1649700svF.LJFF) && Intrinsics.areEqual(this.LJI, c1649700svF.LJI) && Intrinsics.areEqual(this.LJII, c1649700svF.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1649700svF.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1649700svF.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1649700svF.LJIIJ) && this.LJIIJJI == c1649700svF.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1649700svF.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1649700svF.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31;
        IImageModel iImageModel = this.LJ;
        int iHashCode2 = (iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        IImageModel iImageModel2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (iImageModel2 == null ? 0 : iImageModel2.hashCode())) * 31;
        List<C1649710svG> list = this.LJI;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        PageInfo pageInfo = this.LJII;
        int iHashCode5 = (((iHashCode4 + (pageInfo == null ? 0 : pageInfo.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        List<IBaseGift> list2 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<IGiftTopic> list3 = this.LJIIJ;
        int iHashCode7 = (((iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.LJIIJJI) * 31;
        List<IScrollPageNameInfo> list4 = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Map<Integer, Long> map = this.LJIILIIL;
        return iHashCode8 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "PageModel(pageType=" + this.LIZ + ", pageName=" + this.LIZIZ + ", display=" + this.LIZJ + ", eventName=" + this.LIZLLL + ", backgroundImage=" + this.LJ + ", receiversModBg=" + this.LJFF + ", sectionList=" + this.LJI + ", pageInfo=" + this.LJII + ", gifts=" + this.LJIIIIZZ + ", baseGifts=" + this.LJIIIZ + ", topicList=" + this.LJIIJ + ", sortStrategy=" + this.LJIIJJI + ", scrollPageNames=" + this.LJIIL + ", forceInsertMap=" + this.LJIILIIL + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1649700svF(int i, String pageName, boolean z, String eventName, IImageModel iImageModel, IImageModel iImageModel2, List<C1649710svG> list, PageInfo pageInfo, List<Long> gifts, List<? extends IBaseGift> list2, List<? extends IGiftTopic> list3, int i2, List<? extends IScrollPageNameInfo> list4, Map<Integer, Long> map) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        this.LIZ = i;
        this.LIZIZ = pageName;
        this.LIZJ = z;
        this.LIZLLL = eventName;
        this.LJ = iImageModel;
        this.LJFF = iImageModel2;
        this.LJI = list;
        this.LJII = pageInfo;
        this.LJIIIIZZ = gifts;
        this.LJIIIZ = list2;
        this.LJIIJ = list3;
        this.LJIIJJI = i2;
        this.LJIIL = list4;
        this.LJIILIIL = map;
    }
}
