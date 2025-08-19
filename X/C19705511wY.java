package X;

import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11wY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19705511wY implements InterfaceC19626311jm {
    public final List<GameFeedItem> LIZ;
    public final List<GameFeedTabInfo> LIZIZ;
    public final GameStrategyUIStyle LIZJ;
    public final String LIZLLL;
    public final Integer LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C19705511wY() {
        this((List) null, (List) (0 == true ? 1 : 0), (GameStrategyUIStyle) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19705511wY)) {
            return false;
        }
        C19705511wY c19705511wY = (C19705511wY) obj;
        return Intrinsics.areEqual(this.LIZ, c19705511wY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19705511wY.LIZIZ) && this.LIZJ == c19705511wY.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19705511wY.LIZLLL) && Intrinsics.areEqual(this.LJ, c19705511wY.LJ);
    }

    public final int hashCode() {
        List<GameFeedItem> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<GameFeedTabInfo> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        GameStrategyUIStyle gameStrategyUIStyle = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (gameStrategyUIStyle == null ? 0 : gameStrategyUIStyle.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailTabStrategyItemState(feedItems=");
        sb.append(this.LIZ);
        sb.append(", tabs=");
        sb.append(this.LIZIZ);
        sb.append(", uiStyle=");
        sb.append(this.LIZJ);
        sb.append(", tabId=");
        sb.append(this.LIZLLL);
        sb.append(", labelPosition=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C19705511wY LIZJ(C19705511wY c19705511wY, GameStrategyUIStyle gameStrategyUIStyle, Integer num, int i) {
        List<GameFeedItem> list;
        List<GameFeedTabInfo> list2;
        Integer num2 = num;
        GameStrategyUIStyle gameStrategyUIStyle2 = gameStrategyUIStyle;
        String str = null;
        if ((i & 1) != 0) {
            list = c19705511wY.LIZ;
        } else {
            list = null;
        }
        if ((i & 2) != 0) {
            list2 = c19705511wY.LIZIZ;
        } else {
            list2 = null;
        }
        if ((i & 4) != 0) {
            gameStrategyUIStyle2 = c19705511wY.LIZJ;
        }
        if ((i & 8) != 0) {
            str = c19705511wY.LIZLLL;
        }
        if ((i & 16) != 0) {
            num2 = c19705511wY.LJ;
        }
        c19705511wY.getClass();
        return new C19705511wY(list, list2, gameStrategyUIStyle2, str, num2);
    }

    public C19705511wY(List<GameFeedItem> list, List<GameFeedTabInfo> list2, GameStrategyUIStyle gameStrategyUIStyle, String str, Integer num) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = gameStrategyUIStyle;
        this.LIZLLL = str;
        this.LJ = num;
    }

    public /* synthetic */ C19705511wY(List list, List list2, GameStrategyUIStyle gameStrategyUIStyle, String str, int i) {
        this((List<GameFeedItem>) ((i & 1) != 0 ? null : list), (List<GameFeedTabInfo>) ((i & 2) != 0 ? null : list2), (i & 4) != 0 ? null : gameStrategyUIStyle, (i & 8) != 0 ? "" : str, (i & 16) != 0 ? 0 : null);
    }
}
