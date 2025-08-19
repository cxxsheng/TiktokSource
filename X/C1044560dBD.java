package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044560dBD extends CommentChangeEvent {
    public final Comment LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentChangeEvent$UpdateImageProgress:%s", this.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1044560dBD(Comment comment) {
        super(null);
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZIZ = comment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1044560dBD)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1044560dBD) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
