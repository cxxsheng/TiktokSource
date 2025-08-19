package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032060cr3 {
    public final Comment LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1032060cr3)) {
            return false;
        }
        C1032060cr3 c1032060cr3 = (C1032060cr3) obj;
        return Intrinsics.areEqual(this.LIZ, c1032060cr3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1032060cr3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1032060cr3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1032060cr3.LIZLLL);
    }

    public final int hashCode() {
        Comment comment = this.LIZ;
        int iHashCode = (comment == null ? 0 : comment.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenCommentPanelForTopicCommentCardEvent(commentModel=");
        sb.append(this.LIZ);
        sb.append(", businessParams=");
        sb.append(this.LIZIZ);
        sb.append(", logExtra=");
        sb.append(this.LIZJ);
        sb.append(", pageHashCode=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1032060cr3(Comment comment, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Integer num) {
        this.LIZ = comment;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = num;
    }
}
