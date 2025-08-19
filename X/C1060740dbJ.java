package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060740dbJ extends AbstractC1060810dbQ {
    public final CommentRoot<?> LIZ;
    public final CommonAnchorStruct LIZIZ;
    public final VideoCommentPageParam LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1060740dbJ)) {
            return false;
        }
        C1060740dbJ c1060740dbJ = (C1060740dbJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1060740dbJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1060740dbJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1060740dbJ.LIZJ) && this.LIZLLL == c1060740dbJ.LIZLLL;
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        CommonAnchorStruct commonAnchorStruct = this.LIZIZ;
        int iHashCode2 = (iHashCode + (commonAnchorStruct == null ? 0 : commonAnchorStruct.hashCode())) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LIZJ;
        return ((iHashCode2 + (videoCommentPageParam != null ? videoCommentPageParam.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotifyAnchorShowEvent(commentRoot=");
        sb.append(this.LIZ);
        sb.append(", anchorInfo=");
        sb.append(this.LIZIZ);
        sb.append(", param=");
        sb.append(this.LIZJ);
        sb.append(", isDifferent=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1060740dbJ(CommentRoot<?> commentRoot, CommonAnchorStruct commonAnchorStruct, VideoCommentPageParam videoCommentPageParam, boolean z) {
        this.LIZ = commentRoot;
        this.LIZIZ = commonAnchorStruct;
        this.LIZJ = videoCommentPageParam;
        this.LIZLLL = z;
    }
}
