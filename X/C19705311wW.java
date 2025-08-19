package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11wW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19705311wW implements DetailPageViewItemProps {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final List<GameFeedItem> LJFF;
    public final List<GameFeedTabInfo> LJI;
    public final GameStrategyUIStyle LJII;
    public final C19706811wl LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final Integer LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19705311wW)) {
            return false;
        }
        C19705311wW c19705311wW = (C19705311wW) obj;
        return Intrinsics.areEqual(this.LIZ, c19705311wW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19705311wW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19705311wW.LIZJ) && this.LIZLLL == c19705311wW.LIZLLL && this.LJ == c19705311wW.LJ && Intrinsics.areEqual(this.LJFF, c19705311wW.LJFF) && Intrinsics.areEqual(this.LJI, c19705311wW.LJI) && this.LJII == c19705311wW.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c19705311wW.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19705311wW.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19705311wW.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19705311wW.LJIIJJI) && this.LJIIL == c19705311wW.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c19705311wW.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        List<GameFeedItem> list = this.LJFF;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<GameFeedTabInfo> list2 = this.LJI;
        int iHashCode4 = (((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        C19706811wl c19706811wl = this.LJIIIIZZ;
        int iHashCode5 = (((((iHashCode4 + (c19706811wl == null ? 0 : c19706811wl.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31;
        Integer num = this.LJIIJJI;
        int iHashCode6 = (((iHashCode5 + (num == null ? 0 : num.hashCode())) * 31) + this.LJIIL) * 31;
        String str2 = this.LJIILIIL;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "AudienceGameDetailStrategyProps(ID=" + this.LIZ + ", subId=" + this.LIZIZ + ", titleName=" + this.LIZJ + ", hideNav=" + this.LIZLLL + ", enableJumpAll=" + this.LJ + ", feedItems=" + this.LJFF + ", tabs=" + this.LJI + ", uiStyle=" + this.LJII + ", feedItemState=" + this.LJIIIIZZ + ", curPage=" + this.LJIIIZ + ", tabId=" + this.LJIIJ + ", labelPosition=" + this.LJIIJJI + ", viewType=" + this.LJIIL + ", nodeSelector=" + this.LJIILIIL + ')';
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public /* synthetic */ C19705311wW(String str, String str2, String str3, boolean z, boolean z2, List list, List list2, GameStrategyUIStyle gameStrategyUIStyle, String str4, int i, String str5, int i2) {
        this(str, str2, str3, z, z2, (i2 & 32) != 0 ? null : list, (i2 & 64) == 0 ? list2 : null, (i2 & 128) != 0 ? GameStrategyUIStyle.NORMAL : gameStrategyUIStyle, null, "game_detail", str4, null, i, str5);
    }

    public C19705311wW(String ID, String subId, String str, boolean z, boolean z2, List<GameFeedItem> list, List<GameFeedTabInfo> list2, GameStrategyUIStyle uiStyle, C19706811wl c19706811wl, String curPage, String tabId, Integer num, int i, String str2) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(subId, "subId");
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Intrinsics.checkNotNullParameter(curPage, "curPage");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = ID;
        this.LIZIZ = subId;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = list;
        this.LJI = list2;
        this.LJII = uiStyle;
        this.LJIIIIZZ = c19706811wl;
        this.LJIIIZ = curPage;
        this.LJIIJ = tabId;
        this.LJIIJJI = num;
        this.LJIIL = i;
        this.LJIILIIL = str2;
    }
}
