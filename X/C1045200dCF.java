package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045200dCF {
    public final Comment LIZ;
    public final List<Comment> LIZIZ;
    public List<? extends Comment> LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1045200dCF) {
            return CheckNpe.checkEqual(((C1045200dCF) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentTreeNode:%s,%s", LIZJ());
    }

    public final List<Comment> LIZIZ() {
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZIZ);
        mutableList.add(0, this.LIZ);
        return CollectionsKt___CollectionsKt.toList(mutableList);
    }

    public final Comment LIZ(Function1<? super Comment, Boolean> predicate) {
        Object next;
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (predicate.invoke(this.LIZ).booleanValue()) {
            return this.LIZ;
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (predicate.invoke(next).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (Comment) next;
    }

    public C1045200dCF(Comment comment, List<Comment> replyComments) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(replyComments, "replyComments");
        this.LIZ = comment;
        this.LIZIZ = replyComments;
    }
}
