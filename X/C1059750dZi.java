package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.interaction.waterfall.bean.Story2CommentPostStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059750dZi {
    public final Comment LIZ;
    public final Story2CommentPostStatus LIZIZ;

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1059750dZi)) {
            return false;
        }
        C1059750dZi c1059750dZi = (C1059750dZi) obj;
        if (!Intrinsics.areEqual(this.LIZ.getCid(), c1059750dZi.LIZ.getCid()) || this.LIZIZ.getValue() != c1059750dZi.LIZIZ.getValue()) {
            return false;
        }
        return true;
    }

    public C1059750dZi(Comment comment, Story2CommentPostStatus status) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = comment;
        this.LIZIZ = status;
    }
}
