package X;

import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19707911ww implements InterfaceC19626311jm {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public final List<GameFeedItem> LJI;
    public final List<GameFeedTabInfo> LJII;
    public final GameFeedTabInfo LJIIIIZZ;
    public final String LJIIIZ;
    public final GameStrategyUIStyle LJIIJ;
    public final Integer LJIIJJI;
    public final Integer LJIIL;
    public final List<GameFeedTabInfo> LJIILIIL;
    public final Boolean LJIILJJIL;
    public final String LJIILL;

    public C19707911ww() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19707911ww)) {
            return false;
        }
        C19707911ww c19707911ww = (C19707911ww) obj;
        return Intrinsics.areEqual(this.LIZ, c19707911ww.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19707911ww.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19707911ww.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19707911ww.LIZLLL) && Intrinsics.areEqual(this.LJ, c19707911ww.LJ) && Intrinsics.areEqual(this.LJFF, c19707911ww.LJFF) && Intrinsics.areEqual(this.LJI, c19707911ww.LJI) && Intrinsics.areEqual(this.LJII, c19707911ww.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19707911ww.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19707911ww.LJIIIZ) && this.LJIIJ == c19707911ww.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c19707911ww.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19707911ww.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19707911ww.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c19707911ww.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c19707911ww.LJIILL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        List<GameFeedItem> list = this.LJI;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<GameFeedTabInfo> list2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        GameFeedTabInfo gameFeedTabInfo = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (gameFeedTabInfo == null ? 0 : gameFeedTabInfo.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str == null ? 0 : str.hashCode())) * 31;
        GameStrategyUIStyle gameStrategyUIStyle = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (gameStrategyUIStyle == null ? 0 : gameStrategyUIStyle.hashCode())) * 31;
        Integer num3 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (num4 == null ? 0 : num4.hashCode())) * 31;
        List<GameFeedTabInfo> list3 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool5 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str2 = this.LJIILL;
        return iHashCode15 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "StrategyTabState(videoOffset=" + this.LIZ + ", liveOffset=" + this.LIZIZ + ", hasMore=" + this.LIZJ + ", hideTab=" + this.LIZLLL + ", isInit=" + this.LJ + ", isDefault=" + this.LJFF + ", feedItems=" + this.LJI + ", tabs=" + this.LJII + ", curTabInfo=" + this.LJIIIIZZ + ", lastRequestTabId=" + this.LJIIIZ + ", uiStyle=" + this.LJIIJ + ", labelPosition=" + this.LJIIJJI + ", secondaryLabelPosition=" + this.LJIIL + ", secondaryLabels=" + this.LJIILIIL + ", hideChildTab=" + this.LJIILJJIL + ", upperLabel=" + this.LJIILL + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19707911ww(int i) {
        Boolean bool = Boolean.FALSE;
        this(0, 0, bool, bool, bool, bool, CollectionsKt__CollectionsKt.emptyList(), null, null, "", null, 0, 0, null, bool, "");
    }

    public static C19707911ww LIZJ(C19707911ww c19707911ww, Integer num, Integer num2, Boolean bool, Boolean bool2, List list, GameStrategyUIStyle gameStrategyUIStyle, Integer num3, Integer num4, int i) {
        Boolean bool3;
        Boolean bool4;
        List<GameFeedTabInfo> list2;
        GameFeedTabInfo gameFeedTabInfo;
        String str;
        List<GameFeedTabInfo> list3;
        Boolean bool5;
        Integer num5 = num4;
        Integer num6 = num3;
        GameStrategyUIStyle gameStrategyUIStyle2 = gameStrategyUIStyle;
        List list4 = list;
        Boolean bool6 = bool;
        Boolean bool7 = bool2;
        Integer num7 = num2;
        Integer num8 = num;
        if ((i & 1) != 0) {
            num8 = c19707911ww.LIZ;
        }
        if ((i & 2) != 0) {
            num7 = c19707911ww.LIZIZ;
        }
        if ((i & 4) != 0) {
            bool6 = c19707911ww.LIZJ;
        }
        String str2 = null;
        if ((i & 8) != 0) {
            bool3 = c19707911ww.LIZLLL;
        } else {
            bool3 = null;
        }
        if ((i & 16) != 0) {
            bool7 = c19707911ww.LJ;
        }
        if ((i & 32) != 0) {
            bool4 = c19707911ww.LJFF;
        } else {
            bool4 = null;
        }
        if ((i & 64) != 0) {
            list4 = c19707911ww.LJI;
        }
        if ((i & 128) != 0) {
            list2 = c19707911ww.LJII;
        } else {
            list2 = null;
        }
        if ((i & 256) != 0) {
            gameFeedTabInfo = c19707911ww.LJIIIIZZ;
        } else {
            gameFeedTabInfo = null;
        }
        if ((i & 512) != 0) {
            str = c19707911ww.LJIIIZ;
        } else {
            str = null;
        }
        if ((i & 1024) != 0) {
            gameStrategyUIStyle2 = c19707911ww.LJIIJ;
        }
        if ((i & 2048) != 0) {
            num6 = c19707911ww.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            num5 = c19707911ww.LJIIL;
        }
        if ((i & 8192) != 0) {
            list3 = c19707911ww.LJIILIIL;
        } else {
            list3 = null;
        }
        if ((i & 16384) != 0) {
            bool5 = c19707911ww.LJIILJJIL;
        } else {
            bool5 = null;
        }
        if ((i & 32768) != 0) {
            str2 = c19707911ww.LJIILL;
        }
        c19707911ww.getClass();
        return new C19707911ww(num8, num7, bool6, bool3, bool7, bool4, list4, list2, gameFeedTabInfo, str, gameStrategyUIStyle2, num6, num5, list3, bool5, str2);
    }

    public C19707911ww(Integer num, Integer num2, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, List<GameFeedItem> list, List<GameFeedTabInfo> list2, GameFeedTabInfo gameFeedTabInfo, String str, GameStrategyUIStyle gameStrategyUIStyle, Integer num3, Integer num4, List<GameFeedTabInfo> list3, Boolean bool5, String str2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
        this.LJ = bool3;
        this.LJFF = bool4;
        this.LJI = list;
        this.LJII = list2;
        this.LJIIIIZZ = gameFeedTabInfo;
        this.LJIIIZ = str;
        this.LJIIJ = gameStrategyUIStyle;
        this.LJIIJJI = num3;
        this.LJIIL = num4;
        this.LJIILIIL = list3;
        this.LJIILJJIL = bool5;
        this.LJIILL = str2;
    }
}
