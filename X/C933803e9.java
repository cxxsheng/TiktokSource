package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03e9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C933803e9 {

    @SerializedName("comment_list")
    public final List<Comment> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C933803e9) && Intrinsics.areEqual(this.LIZ, ((C933803e9) obj).LIZ);
    }

    public final int hashCode() {
        List<Comment> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemInteractiveInfo(commentList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Comment> LIZ() {
        return this.LIZ;
    }

    public C933803e9() {
        this(null);
    }

    public C933803e9(List<Comment> list) {
        this.LIZ = list;
    }
}
