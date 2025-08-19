package X;

import androidx.compose.foundation.lazy.LazyListState;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Evm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384590Evm {
    public final List<FeedItem> LIZ;
    public final boolean LIZIZ;
    public List<Integer> LIZJ;
    public LazyListState LIZLLL;
    public boolean LJ;

    public C384590Evm() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384590Evm)) {
            return false;
        }
        C384590Evm c384590Evm = (C384590Evm) obj;
        return Intrinsics.areEqual(this.LIZ, c384590Evm.LIZ) && this.LIZIZ == c384590Evm.LIZIZ && Intrinsics.areEqual(this.LIZJ, c384590Evm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c384590Evm.LIZLLL) && this.LJ == c384590Evm.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<Integer> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LazyListState lazyListState = this.LIZLLL;
        return ((iHashCode2 + (lazyListState != null ? lazyListState.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OftenWatchSkyLightUIState(feedItems=");
        sb.append(this.LIZ);
        sb.append(", scrollToFirst=");
        sb.append(this.LIZIZ);
        sb.append(", visibleIndex=");
        sb.append(this.LIZJ);
        sb.append(", listState=");
        sb.append(this.LIZLLL);
        sb.append(", hasHistoryShown=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C384590Evm(int i) {
        this(CollectionsKt__CollectionsKt.emptyList(), true, null, null, false);
    }

    public static C384590Evm LIZ(C384590Evm c384590Evm, List list, boolean z, int i) {
        List<Integer> list2;
        boolean z2;
        boolean z3 = z;
        List feedItems = list;
        if ((i & 1) != 0) {
            feedItems = c384590Evm.LIZ;
        }
        if ((i & 2) != 0) {
            z3 = c384590Evm.LIZIZ;
        }
        LazyListState lazyListState = null;
        if ((i & 4) != 0) {
            list2 = c384590Evm.LIZJ;
        } else {
            list2 = null;
        }
        if ((i & 8) != 0) {
            lazyListState = c384590Evm.LIZLLL;
        }
        if ((i & 16) != 0) {
            z2 = c384590Evm.LJ;
        } else {
            z2 = false;
        }
        c384590Evm.getClass();
        Intrinsics.checkNotNullParameter(feedItems, "feedItems");
        return new C384590Evm(feedItems, z3, list2, lazyListState, z2);
    }

    public C384590Evm(List<FeedItem> feedItems, boolean z, List<Integer> list, LazyListState lazyListState, boolean z2) {
        Intrinsics.checkNotNullParameter(feedItems, "feedItems");
        this.LIZ = feedItems;
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = lazyListState;
        this.LJ = z2;
    }
}
