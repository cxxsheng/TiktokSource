package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2263811DcO {
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public C2263811DcO() {
        this(null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2263811DcO)) {
            return false;
        }
        C2263811DcO c2263811DcO = (C2263811DcO) obj;
        return Intrinsics.areEqual(this.LIZ, c2263811DcO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2263811DcO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2263811DcO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2263811DcO.LIZLLL) && Intrinsics.areEqual(this.LJ, c2263811DcO.LJ) && Intrinsics.areEqual(this.LJFF, c2263811DcO.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendEmojiMobParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", replyCommentId=");
        sb.append(this.LIZIZ);
        sb.append(", replyCommentUid=");
        sb.append(this.LIZJ);
        sb.append(", searchQuery=");
        sb.append(this.LIZLLL);
        sb.append(", groupId=");
        sb.append(this.LJ);
        sb.append(", authorId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2263811DcO(String enterFrom, String groupId, String authorId, int i) {
        enterFrom = (i & 1) != 0 ? "" : enterFrom;
        groupId = (i & 16) != 0 ? "" : groupId;
        authorId = (i & 32) != 0 ? "" : authorId;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        this.LIZ = enterFrom;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = groupId;
        this.LJFF = authorId;
    }
}
