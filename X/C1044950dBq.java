package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044950dBq extends CommentChangeEvent {
    public final CommentListModuleState.ActionType LIZIZ;

    public C1044950dBq() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentChangeEvent$RemoveVideoDescToList:%s", this.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1044950dBq(int i) {
        super(null);
        CommentListModuleState.ActionType actionType = CommentListModuleState.ActionType.REPLACE;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LIZIZ = actionType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1044950dBq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1044950dBq) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
