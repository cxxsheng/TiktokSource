package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046620dEX {
    public final CommentRoot<?> LIZ;
    public final C1047690dGG LIZIZ;
    public final VideoCommentPageParam LIZJ;
    public final C1043750d9u LIZLLL;
    public final LifecycleOwner LJ;

    public C1046620dEX() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1046620dEX)) {
            return false;
        }
        C1046620dEX c1046620dEX = (C1046620dEX) obj;
        return Intrinsics.areEqual(this.LIZ, c1046620dEX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1046620dEX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1046620dEX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1046620dEX.LIZLLL) && Intrinsics.areEqual(this.LJ, c1046620dEX.LJ);
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        C1047690dGG c1047690dGG = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1047690dGG == null ? 0 : c1047690dGG.hashCode())) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (videoCommentPageParam == null ? 0 : videoCommentPageParam.hashCode())) * 31;
        C1043750d9u c1043750d9u = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1043750d9u == null ? 0 : c1043750d9u.hashCode())) * 31;
        LifecycleOwner lifecycleOwner = this.LJ;
        return iHashCode4 + (lifecycleOwner != null ? lifecycleOwner.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideCommonParams(commentRoot=");
        sb.append(this.LIZ);
        sb.append(", cmtContext=");
        sb.append(this.LIZIZ);
        sb.append(", pageParam=");
        sb.append(this.LIZJ);
        sb.append(", commentListVm=");
        sb.append(this.LIZLLL);
        sb.append(", abilityLifecycleOwner=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1046620dEX(int i) {
        this(null, null, null, null, null);
    }

    public C1046620dEX(CommentRoot<?> commentRoot, C1047690dGG c1047690dGG, VideoCommentPageParam videoCommentPageParam, C1043750d9u c1043750d9u, LifecycleOwner lifecycleOwner) {
        this.LIZ = commentRoot;
        this.LIZIZ = c1047690dGG;
        this.LIZJ = videoCommentPageParam;
        this.LIZLLL = c1043750d9u;
        this.LJ = lifecycleOwner;
    }
}
