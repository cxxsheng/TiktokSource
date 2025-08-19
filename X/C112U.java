package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListPayload;
import com.ss.android.ugc.aweme.friends.model.FriendSearchHint;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.112U, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C112U {
    public final FriendSearchHint LIZ;
    public final Pair<List<FriendList>, RawFriendListPayload> LIZIZ;

    public C112U() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C112U)) {
            return false;
        }
        C112U c112u = (C112U) obj;
        return Intrinsics.areEqual(this.LIZ, c112u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c112u.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Pair<List<FriendList>, RawFriendListPayload> pair = this.LIZIZ;
        return iHashCode + (pair == null ? 0 : pair.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RawFamiliarFriendsCount(searchHint=");
        sb.append(this.LIZ);
        sb.append(", preloadFriends=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C112U(int i) {
        this(new FriendSearchHint(null, 7), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C112U(FriendSearchHint searchHint, Pair<? extends List<? extends FriendList>, RawFriendListPayload> pair) {
        Intrinsics.checkNotNullParameter(searchHint, "searchHint");
        this.LIZ = searchHint;
        this.LIZIZ = pair;
    }

    public static C112U LIZ(C112U c112u, FriendSearchHint searchHint, Pair pair, int i) {
        if ((i & 1) != 0) {
            searchHint = c112u.LIZ;
        }
        if ((i & 2) != 0) {
            pair = c112u.LIZIZ;
        }
        c112u.getClass();
        Intrinsics.checkNotNullParameter(searchHint, "searchHint");
        return new C112U(searchHint, pair);
    }
}
