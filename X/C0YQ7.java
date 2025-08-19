package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YQ7, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YQ7 {

    @SerializedName("comment_info")
    public C0YQ8 LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0YQ7) && Intrinsics.areEqual(this.LIZ, ((C0YQ7) obj).LIZ);
    }

    public final int hashCode() {
        C0YQ8 c0yq8 = this.LIZ;
        if (c0yq8 == null) {
            return 0;
        }
        return c0yq8.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopicCommentModel(commentInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0YQ7() {
        this(null);
    }

    public final Comment LIZ() {
        C0YQ8 c0yq8 = this.LIZ;
        if (c0yq8 != null) {
            return c0yq8.LIZ();
        }
        return null;
    }

    public final void LIZIZ(C0YQ8 c0yq8) {
        this.LIZ = c0yq8;
    }

    public C0YQ7(C0YQ8 c0yq8) {
        this.LIZ = c0yq8;
    }
}
