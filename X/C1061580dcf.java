package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dcf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061580dcf implements ICommentGroupData {
    public final String LIZ;
    public long LIZIZ;
    public final User LIZJ;
    public final Aweme LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1061580dcf)) {
            return false;
        }
        C1061580dcf c1061580dcf = (C1061580dcf) obj;
        return Intrinsics.areEqual(this.LIZ, c1061580dcf.LIZ) && this.LIZIZ == c1061580dcf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1061580dcf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1061580dcf.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        User user = this.LIZJ;
        int iHashCode2 = (i + (user == null ? 0 : user.hashCode())) * 31;
        Aweme aweme = this.LIZLLL;
        return iHashCode2 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HunterGroupData(groupID=");
        sb.append(this.LIZ);
        sb.append(", commentCountTotal=");
        sb.append(this.LIZIZ);
        sb.append(", author=");
        sb.append(this.LIZJ);
        sb.append(", aweme=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
    public final String getGroupId() {
        return this.LIZ;
    }

    public C1061580dcf(String groupID, long j, User user, Aweme aweme) {
        Intrinsics.checkNotNullParameter(groupID, "groupID");
        this.LIZ = groupID;
        this.LIZIZ = j;
        this.LIZJ = user;
        this.LIZLLL = aweme;
    }
}
