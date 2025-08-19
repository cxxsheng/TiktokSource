package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d4J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040280d4J {
    public final C1040310d4M LIZ;
    public final VideoCommentPageParam LIZIZ;
    public final CommentRoot<?> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1040280d4J)) {
            return false;
        }
        C1040280d4J c1040280d4J = (C1040280d4J) obj;
        return Intrinsics.areEqual(this.LIZ, c1040280d4J.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1040280d4J.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1040280d4J.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        VideoCommentPageParam videoCommentPageParam = this.LIZIZ;
        int iHashCode2 = (iHashCode + (videoCommentPageParam == null ? 0 : videoCommentPageParam.hashCode())) * 31;
        CommentRoot<?> commentRoot = this.LIZJ;
        return iHashCode2 + (commentRoot != null ? commentRoot.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractiveInterceptorParams(diggParams=");
        sb.append(this.LIZ);
        sb.append(", pageParams=");
        sb.append(this.LIZIZ);
        sb.append(", commentRoot=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1040280d4J(C1040310d4M diggParams, VideoCommentPageParam videoCommentPageParam, CommentRoot<?> commentRoot) {
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
        this.LIZ = diggParams;
        this.LIZIZ = videoCommentPageParam;
        this.LIZJ = commentRoot;
    }
}
