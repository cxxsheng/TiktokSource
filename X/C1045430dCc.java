package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045430dCc extends AbstractC1045550dCo {
    public final Comment LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentChangeEvent$AddCmtManagerReplyComment:%s", this.LIZIZ);
    }

    public C1045430dCc(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZIZ = comment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045430dCc)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1045430dCc) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
