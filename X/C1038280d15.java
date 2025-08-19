package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d15, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038280d15 {
    public final CommentItemViewState LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final CommentRoot<?> LJ;
    public final VideoCommentPageParam LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1038280d15)) {
            return false;
        }
        C1038280d15 c1038280d15 = (C1038280d15) obj;
        return Intrinsics.areEqual(this.LIZ, c1038280d15.LIZ) && this.LIZIZ == c1038280d15.LIZIZ && this.LIZJ == c1038280d15.LIZJ && this.LIZLLL == c1038280d15.LIZLLL && Intrinsics.areEqual(this.LJ, c1038280d15.LJ) && Intrinsics.areEqual(this.LJFF, c1038280d15.LJFF);
    }

    public final int hashCode() {
        CommentItemViewState commentItemViewState = this.LIZ;
        int iHashCode = (((((((commentItemViewState == null ? 0 : commentItemViewState.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        CommentRoot<?> commentRoot = this.LJ;
        int iHashCode2 = (iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LJFF;
        return iHashCode2 + (videoCommentPageParam != null ? videoCommentPageParam.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggBuryPayload(commentItemViewState=");
        sb.append(this.LIZ);
        sb.append(", visible=");
        sb.append(this.LIZIZ);
        sb.append(", isFakeAction=");
        sb.append(this.LIZJ);
        sb.append(", shouldShowDiggCountInFakeAction=");
        sb.append(this.LIZLLL);
        sb.append(", commentRoot=");
        sb.append(this.LJ);
        sb.append(", pageParam=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1038280d15(CommentItemViewState commentItemViewState, VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot, boolean z, boolean z2, boolean z3) {
        this.LIZ = commentItemViewState;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = commentRoot;
        this.LJFF = videoCommentPageParam;
    }
}
