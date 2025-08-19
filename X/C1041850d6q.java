package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041850d6q {
    public final String LIZ;
    public final String LIZIZ;
    public final CommentRoot<?> LIZJ;
    public final Comment LIZLLL;
    public final boolean LJ;
    public int LJFF;
    public final String LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1041850d6q() {
        int i = NitaOptAB.OPEN_ALL;
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, false, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1041850d6q)) {
            return false;
        }
        C1041850d6q c1041850d6q = (C1041850d6q) obj;
        return Intrinsics.areEqual(this.LIZ, c1041850d6q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1041850d6q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1041850d6q.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1041850d6q.LIZLLL) && this.LJ == c1041850d6q.LJ && this.LJFF == c1041850d6q.LJFF && Intrinsics.areEqual(this.LJI, c1041850d6q.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CommentRoot<?> commentRoot = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        Comment comment = this.LIZLLL;
        int iHashCode4 = (((((iHashCode3 + (comment == null ? 0 : comment.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31;
        String str2 = this.LJI;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentActionNode(actionName=");
        sb.append(this.LIZ);
        sb.append(", btmPage=");
        sb.append(this.LIZIZ);
        sb.append(", commentRoot=");
        sb.append(this.LIZJ);
        sb.append(", comment=");
        sb.append(this.LIZLLL);
        sb.append(", needReportInstant=");
        sb.append(this.LJ);
        sb.append(", index=");
        sb.append(this.LJFF);
        sb.append(", actionScene=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1041850d6q(String str, String str2, CommentRoot commentRoot, Comment comment, boolean z, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : commentRoot, (i & 8) == 0 ? comment : null, (i & 16) != 0 ? false : z, 0, null);
    }

    public C1041850d6q(String actionName, String str, CommentRoot<?> commentRoot, Comment comment, boolean z, int i, String str2) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.LIZ = actionName;
        this.LIZIZ = str;
        this.LIZJ = commentRoot;
        this.LIZLLL = comment;
        this.LJ = z;
        this.LJFF = i;
        this.LJI = str2;
    }
}
