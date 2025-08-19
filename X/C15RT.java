package X;

import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.commentv3.data.FetchFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15RT, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15RT {
    public final List<CommentNodeVO> LIZ;
    public final FetchFrom LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15RT) {
            return CheckNpe.checkEqual(((C15RT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentsModel:%s,%s", LIZ());
    }

    public C15RT(List<CommentNodeVO> comments, FetchFrom from) {
        Intrinsics.checkNotNullParameter(comments, "comments");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = comments;
        this.LIZIZ = from;
    }
}
