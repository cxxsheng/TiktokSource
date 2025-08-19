package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cr2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032050cr2 {
    public final CommentRoot<?> LIZ;
    public final VideoCommentPageParam LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1032050cr2)) {
            return false;
        }
        C1032050cr2 c1032050cr2 = (C1032050cr2) obj;
        return Intrinsics.areEqual(this.LIZ, c1032050cr2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1032050cr2.LIZIZ);
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LIZIZ;
        return iHashCode + (videoCommentPageParam != null ? videoCommentPageParam.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderParam(commentRoot=");
        sb.append(this.LIZ);
        sb.append(", videoCommentPageParam=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1032050cr2(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot) {
        this.LIZ = commentRoot;
        this.LIZIZ = videoCommentPageParam;
    }
}
