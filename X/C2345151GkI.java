package X;

import com.bytedance.android.livesdk.livecommerce.base.paging.PageListLoadStatus;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageBottomData;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageDynamicOpenRegion;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.Toggle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345151GkI implements InterfaceC374030Eek {
    public final List<PromotionCategory> LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final C2345201GkN LIZLLL;
    public final LivePromotionPageBottomData LJ;
    public final C2345101GkD LJFF;
    public final C2344681GjX<PageListLoadStatus> LJI;
    public final String LJII;
    public final Toggle LJIIIIZZ;
    public final LivePromotionPageDynamicOpenRegion LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;

    public C2345151GkI() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2345151GkI)) {
            return false;
        }
        C2345151GkI c2345151GkI = (C2345151GkI) obj;
        return Intrinsics.areEqual(this.LIZ, c2345151GkI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2345151GkI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2345151GkI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2345151GkI.LIZLLL) && Intrinsics.areEqual(this.LJ, c2345151GkI.LJ) && Intrinsics.areEqual(this.LJFF, c2345151GkI.LJFF) && Intrinsics.areEqual(this.LJI, c2345151GkI.LJI) && Intrinsics.areEqual(this.LJII, c2345151GkI.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2345151GkI.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2345151GkI.LJIIIZ) && this.LJIIJ == c2345151GkI.LJIIJ && this.LJIIJJI == c2345151GkI.LJIIJJI;
    }

    public final int hashCode() {
        List<PromotionCategory> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        C2345201GkN c2345201GkN = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2345201GkN == null ? 0 : c2345201GkN.hashCode())) * 31;
        LivePromotionPageBottomData livePromotionPageBottomData = this.LJ;
        int iHashCode5 = (iHashCode4 + (livePromotionPageBottomData == null ? 0 : livePromotionPageBottomData.hashCode())) * 31;
        C2345101GkD c2345101GkD = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c2345101GkD == null ? 0 : c2345101GkD.hashCode())) * 31;
        C2344681GjX<PageListLoadStatus> c2344681GjX = this.LJI;
        int iHashCode7 = (iHashCode6 + (c2344681GjX == null ? 0 : c2344681GjX.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Toggle toggle = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (toggle == null ? 0 : toggle.hashCode())) * 31;
        LivePromotionPageDynamicOpenRegion livePromotionPageDynamicOpenRegion = this.LJIIIZ;
        return ((((iHashCode9 + (livePromotionPageDynamicOpenRegion != null ? livePromotionPageDynamicOpenRegion.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + this.LJIIJJI;
    }

    public final String toString() {
        return "LivePromotionListState(categoryInfo=" + this.LIZ + ", categoryStyle=" + this.LIZIZ + ", categorySkinType=" + this.LIZJ + ", promotionBackground=" + this.LIZLLL + ", bottomData=" + this.LJ + ", listBannerInfo=" + this.LJFF + ", loadInitialStatus=" + this.LJI + ", listBackgroundColor=" + this.LJII + ", toggle=" + this.LJIIIIZZ + ", openRegion=" + this.LJIIIZ + ", showProductCardStyle=" + this.LJIIJ + ", headerAreaMarginBottom=" + this.LJIIJJI + ')';
    }

    public /* synthetic */ C2345151GkI(int i) {
        this(null, null, null, null, null, null, null, null, null, null, false, 0);
    }

    public C2345151GkI(List<PromotionCategory> list, Integer num, String str, C2345201GkN c2345201GkN, LivePromotionPageBottomData livePromotionPageBottomData, C2345101GkD c2345101GkD, C2344681GjX<PageListLoadStatus> c2344681GjX, String str2, Toggle toggle, LivePromotionPageDynamicOpenRegion livePromotionPageDynamicOpenRegion, boolean z, int i) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = c2345201GkN;
        this.LJ = livePromotionPageBottomData;
        this.LJFF = c2345101GkD;
        this.LJI = c2344681GjX;
        this.LJII = str2;
        this.LJIIIIZZ = toggle;
        this.LJIIIZ = livePromotionPageDynamicOpenRegion;
        this.LJIIJ = z;
        this.LJIIJJI = i;
    }

    public static C2345151GkI LIZ(C2345151GkI c2345151GkI, List list, Integer num, String str, C2345201GkN c2345201GkN, C2345101GkD c2345101GkD, C2344681GjX c2344681GjX, String str2, Toggle toggle, LivePromotionPageDynamicOpenRegion livePromotionPageDynamicOpenRegion, boolean z, int i, int i2) {
        LivePromotionPageBottomData livePromotionPageBottomData;
        int i3 = i;
        boolean z2 = z;
        LivePromotionPageDynamicOpenRegion livePromotionPageDynamicOpenRegion2 = livePromotionPageDynamicOpenRegion;
        Toggle toggle2 = toggle;
        String str3 = str2;
        C2344681GjX c2344681GjX2 = c2344681GjX;
        C2345101GkD c2345101GkD2 = c2345101GkD;
        C2345201GkN c2345201GkN2 = c2345201GkN;
        String str4 = str;
        Integer num2 = num;
        List list2 = list;
        if ((i2 & 1) != 0) {
            list2 = c2345151GkI.LIZ;
        }
        if ((i2 & 2) != 0) {
            num2 = c2345151GkI.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            str4 = c2345151GkI.LIZJ;
        }
        if ((i2 & 8) != 0) {
            c2345201GkN2 = c2345151GkI.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            livePromotionPageBottomData = c2345151GkI.LJ;
        } else {
            livePromotionPageBottomData = null;
        }
        if ((i2 & 32) != 0) {
            c2345101GkD2 = c2345151GkI.LJFF;
        }
        if ((i2 & 64) != 0) {
            c2344681GjX2 = c2345151GkI.LJI;
        }
        if ((i2 & 128) != 0) {
            str3 = c2345151GkI.LJII;
        }
        if ((i2 & 256) != 0) {
            toggle2 = c2345151GkI.LJIIIIZZ;
        }
        if ((i2 & 512) != 0) {
            livePromotionPageDynamicOpenRegion2 = c2345151GkI.LJIIIZ;
        }
        if ((i2 & 1024) != 0) {
            z2 = c2345151GkI.LJIIJ;
        }
        if ((i2 & 2048) != 0) {
            i3 = c2345151GkI.LJIIJJI;
        }
        c2345151GkI.getClass();
        return new C2345151GkI(list2, num2, str4, c2345201GkN2, livePromotionPageBottomData, c2345101GkD2, c2344681GjX2, str3, toggle2, livePromotionPageDynamicOpenRegion2, z2, i3);
    }
}
