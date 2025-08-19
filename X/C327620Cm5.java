package X;

import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.bottomnav.BottomNavVO;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO;
import com.bytedance.android.shopping.anchorv4.topnav.TopNavVO;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cm5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327620Cm5 {
    public final C326790Ckk LIZ;
    public final List<ISlcAdapterItem> LIZIZ;
    public final BottomButtonVO LIZJ;
    public final TopRightControlsVO LIZLLL;
    public final TopNavVO LJ;
    public final BottomNavVO LJFF;
    public final TopBannerVO LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C327620Cm5)) {
            return false;
        }
        C327620Cm5 c327620Cm5 = (C327620Cm5) obj;
        return Intrinsics.areEqual(this.LIZ, c327620Cm5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c327620Cm5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c327620Cm5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c327620Cm5.LIZLLL) && Intrinsics.areEqual(this.LJ, c327620Cm5.LJ) && Intrinsics.areEqual(this.LJFF, c327620Cm5.LJFF) && Intrinsics.areEqual(this.LJI, c327620Cm5.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        BottomButtonVO bottomButtonVO = this.LIZJ;
        int iHashCode2 = (iHashCode + (bottomButtonVO == null ? 0 : bottomButtonVO.hashCode())) * 31;
        TopRightControlsVO topRightControlsVO = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (topRightControlsVO == null ? 0 : topRightControlsVO.hashCode())) * 31;
        TopNavVO topNavVO = this.LJ;
        int iHashCode4 = (iHashCode3 + (topNavVO == null ? 0 : topNavVO.hashCode())) * 31;
        BottomNavVO bottomNavVO = this.LJFF;
        int iHashCode5 = (iHashCode4 + (bottomNavVO == null ? 0 : bottomNavVO.hashCode())) * 31;
        TopBannerVO topBannerVO = this.LJI;
        return iHashCode5 + (topBannerVO != null ? topBannerVO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FirstScreenData(collapseInfo=");
        sb.append(this.LIZ);
        sb.append(", componentVOS=");
        sb.append(this.LIZIZ);
        sb.append(", bottomButtonVO=");
        sb.append(this.LIZJ);
        sb.append(", topRightControlsVO=");
        sb.append(this.LIZLLL);
        sb.append(", topNavVO=");
        sb.append(this.LJ);
        sb.append(", bottomNavVO=");
        sb.append(this.LJFF);
        sb.append(", topBannerVO=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C327620Cm5(C326790Ckk collapseInfo, List<? extends ISlcAdapterItem> componentVOS, BottomButtonVO bottomButtonVO, TopRightControlsVO topRightControlsVO, TopNavVO topNavVO, BottomNavVO bottomNavVO, TopBannerVO topBannerVO) {
        Intrinsics.checkNotNullParameter(collapseInfo, "collapseInfo");
        Intrinsics.checkNotNullParameter(componentVOS, "componentVOS");
        this.LIZ = collapseInfo;
        this.LIZIZ = componentVOS;
        this.LIZJ = bottomButtonVO;
        this.LIZLLL = topRightControlsVO;
        this.LJ = topNavVO;
        this.LJFF = bottomNavVO;
        this.LJI = topBannerVO;
    }
}
