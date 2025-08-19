package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037380czd implements InterfaceC374110Ees {
    public final CommentRoot<?> LIZ;
    public final VideoCommentPageParam LIZIZ;
    public final boolean LIZJ;
    public final AbstractC1058070dX0 LIZLLL;

    public C1037380czd() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1037380czd)) {
            return false;
        }
        C1037380czd c1037380czd = (C1037380czd) obj;
        return Intrinsics.areEqual(this.LIZ, c1037380czd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1037380czd.LIZIZ) && this.LIZJ == c1037380czd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1037380czd.LIZLLL);
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (videoCommentPageParam == null ? 0 : videoCommentPageParam.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        AbstractC1058070dX0 abstractC1058070dX0 = this.LIZLLL;
        return iHashCode2 + (abstractC1058070dX0 != null ? abstractC1058070dX0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListState(commentRoot=");
        sb.append(this.LIZ);
        sb.append(", pageParam=");
        sb.append(this.LIZIZ);
        sb.append(", differentAweme=");
        sb.append(this.LIZJ);
        sb.append(", lifeCycleEvent=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1037380czd(CommentRoot commentRoot, VideoCommentPageParam videoCommentPageParam) {
        this.LIZ = commentRoot;
        this.LIZIZ = videoCommentPageParam;
        this.LIZJ = true;
        this.LIZLLL = null;
    }
}
