package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.lottery.LotteryEventType;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051050dLg {
    public final LotteryEventType LIZ;
    public final Comment LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1051050dLg)) {
            return false;
        }
        C1051050dLg c1051050dLg = (C1051050dLg) obj;
        return this.LIZ == c1051050dLg.LIZ && Intrinsics.areEqual(this.LIZIZ, c1051050dLg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1051050dLg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1051050dLg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1051050dLg.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Comment comment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (comment == null ? 0 : comment.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LotteryEvent(type=");
        sb.append(this.LIZ);
        sb.append(", comment=");
        sb.append(this.LIZIZ);
        sb.append(", lotteryQuickComments=");
        sb.append(this.LIZJ);
        sb.append(", lotteryId=");
        sb.append(this.LIZLLL);
        sb.append(", commentId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1051050dLg(LotteryEventType lotteryEventType, Comment comment, int i) {
        this(lotteryEventType, (i & 2) != 0 ? null : comment, null, null, null);
    }

    public C1051050dLg(LotteryEventType type, Comment comment, List<String> list, String str, String str2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = comment;
        this.LIZJ = list;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
