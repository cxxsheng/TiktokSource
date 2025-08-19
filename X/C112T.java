package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListPayload;
import com.ss.android.ugc.aweme.friends.viewmodel.ShownDataType;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.112T, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C112T {
    public final ShownDataType LIZ;
    public final int LIZIZ;
    public final Pair<List<FriendList>, RawFriendListPayload> LIZJ;
    public final List<String> LIZLLL;
    public final int LJ;
    public final String LJFF;

    public C112T() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C112T)) {
            return false;
        }
        C112T c112t = (C112T) obj;
        return this.LIZ == c112t.LIZ && this.LIZIZ == c112t.LIZIZ && Intrinsics.areEqual(this.LIZJ, c112t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c112t.LIZLLL) && this.LJ == c112t.LJ && Intrinsics.areEqual(this.LJFF, c112t.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Pair<List<FriendList>, RawFriendListPayload> pair = this.LIZJ;
        return ((((((iHashCode + (pair == null ? 0 : pair.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RawFamiliarFriendsState(showedDataType=");
        sb.append(this.LIZ);
        sb.append(", recommendCount=");
        sb.append(this.LIZIZ);
        sb.append(", preloadFriends=");
        sb.append(this.LIZJ);
        sb.append(", familiarUidList=");
        sb.append(this.LIZLLL);
        sb.append(", friendsCountOfFirstPage=");
        sb.append(this.LJ);
        sb.append(", friendsCount=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C112T(int i) {
        this(ShownDataType.SHOWN_DATA_TYPE_UNKNOWN, 0, null, CollectionsKt__CollectionsKt.emptyList(), 0, "");
    }

    public static C112T LIZ(C112T c112t, ShownDataType shownDataType, int i, List list, int i2) {
        Pair<List<FriendList>, RawFriendListPayload> pair;
        int i3;
        List familiarUidList = list;
        int i4 = i;
        ShownDataType showedDataType = shownDataType;
        if ((i2 & 1) != 0) {
            showedDataType = c112t.LIZ;
        }
        if ((i2 & 2) != 0) {
            i4 = c112t.LIZIZ;
        }
        String friendsCount = null;
        if ((i2 & 4) != 0) {
            pair = c112t.LIZJ;
        } else {
            pair = null;
        }
        if ((i2 & 8) != 0) {
            familiarUidList = c112t.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            i3 = c112t.LJ;
        } else {
            i3 = 0;
        }
        if ((i2 & 32) != 0) {
            friendsCount = c112t.LJFF;
        }
        c112t.getClass();
        Intrinsics.checkNotNullParameter(showedDataType, "showedDataType");
        Intrinsics.checkNotNullParameter(familiarUidList, "familiarUidList");
        Intrinsics.checkNotNullParameter(friendsCount, "friendsCount");
        return new C112T(showedDataType, i4, pair, familiarUidList, i3, friendsCount);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C112T(ShownDataType showedDataType, int i, Pair<? extends List<? extends FriendList>, RawFriendListPayload> pair, List<String> familiarUidList, int i2, String friendsCount) {
        Intrinsics.checkNotNullParameter(showedDataType, "showedDataType");
        Intrinsics.checkNotNullParameter(familiarUidList, "familiarUidList");
        Intrinsics.checkNotNullParameter(friendsCount, "friendsCount");
        this.LIZ = showedDataType;
        this.LIZIZ = i;
        this.LIZJ = pair;
        this.LIZLLL = familiarUidList;
        this.LJ = i2;
        this.LJFF = friendsCount;
    }
}
