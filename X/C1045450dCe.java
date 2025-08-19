package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045450dCe extends CommentChangeEvent {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045450dCe)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyTreeCommentDeleted(comment=");
        sb.append((Object) null);
        sb.append(", commentTreeNode=");
        sb.append((Object) null);
        sb.append(", replyIndex=");
        sb.append(0);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
