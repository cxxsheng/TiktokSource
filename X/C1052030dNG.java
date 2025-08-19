package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dNG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052030dNG implements ICommentGroupData {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final Comment LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1052030dNG)) {
            return false;
        }
        C1052030dNG c1052030dNG = (C1052030dNG) obj;
        return Intrinsics.areEqual(this.LIZ, c1052030dNG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1052030dNG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1052030dNG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1052030dNG.LIZLLL) && Intrinsics.areEqual(this.LJ, c1052030dNG.LJ) && this.LJFF == c1052030dNG.LJFF;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Comment comment = this.LIZJ;
        int iHashCode2 = (((iHashCode + (comment == null ? 0 : comment.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        Integer num = this.LJ;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotFlowFullGroupData(originAweme=");
        sb.append(this.LIZ);
        sb.append(", outAid=");
        sb.append(this.LIZIZ);
        sb.append(", comment=");
        sb.append(this.LIZJ);
        sb.append(", trendingTopic=");
        sb.append(this.LIZLLL);
        sb.append(", tabId=");
        sb.append(this.LJ);
        sb.append(", canShowVideo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
    public final String getGroupId() {
        String awemeId;
        Comment comment = this.LIZJ;
        if (comment == null || (awemeId = comment.getAwemeId()) == null) {
            return "";
        }
        return awemeId;
    }

    public C1052030dNG(Aweme aweme, Comment comment, String trendingTopic) {
        Intrinsics.checkNotNullParameter(trendingTopic, "trendingTopic");
        this.LIZ = aweme;
        this.LIZIZ = "";
        this.LIZJ = comment;
        this.LIZLLL = trendingTopic;
        this.LJ = null;
        this.LJFF = false;
    }
}
