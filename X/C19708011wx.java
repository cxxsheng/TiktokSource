package X;

import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19708011wx implements InterfaceC673990QPa {
    public final List<GameFeedItem> LIZ;
    public final List<GameFeedTabInfo> LIZIZ;
    public Boolean LIZJ;
    public Boolean LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public final GameStrategyUIStyle LJI;
    public final C19706811wl LJII;
    public final String LJIIIIZZ;
    public final C19708111wy LJIIIZ;
    public final GameFeedTabInfo LJIIJ;
    public final String LJIIJJI;
    public final Integer LJIIL;
    public final Integer LJIILIIL;
    public final List<GameFeedTabInfo> LJIILJJIL;
    public final Boolean LJIILL;
    public final String LJIILLIIL;
    public final Integer LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19708011wx)) {
            return false;
        }
        C19708011wx c19708011wx = (C19708011wx) obj;
        return Intrinsics.areEqual(this.LIZ, c19708011wx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19708011wx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19708011wx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19708011wx.LIZLLL) && Intrinsics.areEqual(this.LJ, c19708011wx.LJ) && Intrinsics.areEqual(this.LJFF, c19708011wx.LJFF) && this.LJI == c19708011wx.LJI && Intrinsics.areEqual(this.LJII, c19708011wx.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19708011wx.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19708011wx.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19708011wx.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19708011wx.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19708011wx.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19708011wx.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c19708011wx.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c19708011wx.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c19708011wx.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c19708011wx.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c19708011wx.LJIJ) && Intrinsics.areEqual(this.LJIJI, c19708011wx.LJIJI);
    }

    public final int hashCode() {
        List<GameFeedItem> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<GameFeedTabInfo> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJFF;
        int iHashCode6 = (((iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        C19706811wl c19706811wl = this.LJII;
        int iHashCode7 = (iHashCode6 + (c19706811wl == null ? 0 : c19706811wl.hashCode())) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        C19708111wy c19708111wy = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (c19708111wy == null ? 0 : c19708111wy.hashCode())) * 31;
        GameFeedTabInfo gameFeedTabInfo = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (gameFeedTabInfo == null ? 0 : gameFeedTabInfo.hashCode())) * 31;
        String str2 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<GameFeedTabInfo> list3 = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool5 = this.LJIILL;
        int iHashCode15 = (iHashCode14 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str3 = this.LJIILLIIL;
        int iHashCode16 = (iHashCode15 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.LJIIZILJ;
        int iHashCode17 = (iHashCode16 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.LJIJ;
        int iHashCode18 = (iHashCode17 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIJI;
        return iHashCode18 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return "GameStrategyTabWidgetProps(feedItems=" + this.LIZ + ", tabs=" + this.LIZIZ + ", hasMore=" + this.LIZJ + ", hideTab=" + this.LIZLLL + ", isInit=" + this.LJ + ", isDefault=" + this.LJFF + ", uiStyle=" + this.LJI + ", feedItemState=" + this.LJII + ", curPage=" + this.LJIIIIZZ + ", detailFeedList=" + this.LJIIIZ + ", curTabInfo=" + this.LJIIJ + ", lastRequestTabId=" + this.LJIIJJI + ", labelPosition=" + this.LJIIL + ", secondaryLabelPosition=" + this.LJIILIIL + ", secondaryLabels=" + this.LJIILJJIL + ", hideChildTab=" + this.LJIILL + ", upperLabel=" + this.LJIILLIIL + ", dialogState=" + this.LJIIZILJ + ", tabId=" + this.LJIJ + ", tabName=" + this.LJIJI + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19708011wx(String str, String str2) {
        Boolean bool = Boolean.FALSE;
        this(null, null, bool, bool, bool, bool, GameStrategyUIStyle.LOADING, null, null, null, null, "", 0, 0, null, bool, "", 0, str, str2);
    }

    public C19708011wx(List<GameFeedItem> list, List<GameFeedTabInfo> list2, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, GameStrategyUIStyle uiStyle, C19706811wl c19706811wl, String str, C19708111wy c19708111wy, GameFeedTabInfo gameFeedTabInfo, String str2, Integer num, Integer num2, List<GameFeedTabInfo> list3, Boolean bool5, String str3, Integer num3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
        this.LJ = bool3;
        this.LJFF = bool4;
        this.LJI = uiStyle;
        this.LJII = c19706811wl;
        this.LJIIIIZZ = str;
        this.LJIIIZ = c19708111wy;
        this.LJIIJ = gameFeedTabInfo;
        this.LJIIJJI = str2;
        this.LJIIL = num;
        this.LJIILIIL = num2;
        this.LJIILJJIL = list3;
        this.LJIILL = bool5;
        this.LJIILLIIL = str3;
        this.LJIIZILJ = num3;
        this.LJIJ = str4;
        this.LJIJI = str5;
    }
}
