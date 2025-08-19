package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047940dGf extends AbstractC1047960dGh {
    public final CommentRoot<?> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1047940dGf) && Intrinsics.areEqual(this.LIZ, ((C1047940dGf) obj).LIZ);
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        if (commentRoot == null) {
            return 0;
        }
        return commentRoot.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentRootChange(newCommentRoot=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1047940dGf(CommentRoot<?> commentRoot) {
        this.LIZ = commentRoot;
    }
}
