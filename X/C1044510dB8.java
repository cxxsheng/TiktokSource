package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dB8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044510dB8 extends CommentChangeEvent {
    public final Comment LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1044510dB8) {
            return CheckNpe.checkEqual(((C1044510dB8) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentChangeEvent$UpdateComment:%s,%s,%s,%s", LIZLLL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1044510dB8(Comment comment) {
        super(null);
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZIZ = comment;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = false;
    }
}
