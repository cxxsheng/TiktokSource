package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d9H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043360d9H extends AbstractC1043350d9G {
    public final CommentRoot<?> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1043360d9H) && Intrinsics.areEqual(this.LIZ, ((C1043360d9H) obj).LIZ);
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
        sb.append("CommentRootChanged(commentRoot=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1043360d9H(CommentRoot<?> commentRoot) {
        this.LIZ = commentRoot;
    }
}
