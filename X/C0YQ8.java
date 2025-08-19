package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YQ8, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YQ8 {

    @SerializedName("comment_data")
    public Comment LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0YQ8) && Intrinsics.areEqual(this.LIZ, ((C0YQ8) obj).LIZ);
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
        sb.append("CommentInfo(comment=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Comment LIZ() {
        return this.LIZ;
    }

    public C0YQ8() {
        this(null);
    }

    public final void LIZIZ(Comment comment) {
        this.LIZ = comment;
    }

    public C0YQ8(Comment comment) {
        this.LIZ = comment;
    }
}
