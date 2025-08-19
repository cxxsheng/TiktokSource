package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051150dLq {
    public final Comment LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1051150dLq) && Intrinsics.areEqual(this.LIZ, ((C1051150dLq) obj).LIZ);
    }

    public final int hashCode() {
        Comment comment = this.LIZ;
        if (comment == null) {
            return 0;
        }
        return comment.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishSuccessCallbackParam(comment=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1051150dLq(Comment comment) {
        this.LIZ = comment;
    }
}
