package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ITy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471430ITy extends CommentChangeEvent {
    public final Exception LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471430ITy) {
            return CheckNpe.checkEqual(((C471430ITy) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentChangeEvent$RefreshCommentsFailed:%s,%s", LIZLLL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C471430ITy(boolean z, Exception e) {
        super(null);
        Intrinsics.checkNotNullParameter(e, "e");
        this.LIZIZ = e;
        this.LIZJ = z;
    }
}
