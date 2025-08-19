package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d9J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043380d9J extends AbstractC1043350d9G {
    public final Comment LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentAdapterCustomEvent$InsertNewFakeComment:%s", this.LIZ);
    }

    public C1043380d9J(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = comment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1043380d9J)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1043380d9J) obj).LIZ}, new Object[]{this.LIZ});
    }
}
