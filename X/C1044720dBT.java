package X;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044720dBT extends AbstractC1044730dBU {
    public final int LIZ;
    public final ICommentItem LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1044720dBT) {
            return CheckNpe.checkEqual(((C1044720dBT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentListEvent$AddNotCommentItemToList:%s,%s", LIZ());
    }

    public C1044720dBT(int i, ICommentItem comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = i;
        this.LIZIZ = comment;
    }
}
