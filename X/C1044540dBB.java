package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.CommentEvaluateData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044540dBB extends CommentChangeEvent {
    public final CommentEvaluateData LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentChangeEvent$UpdateEvaluateResult:%s", this.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1044540dBB(CommentEvaluateData evaluateRes) {
        super(null);
        Intrinsics.checkNotNullParameter(evaluateRes, "evaluateRes");
        this.LIZIZ = evaluateRes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1044540dBB)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1044540dBB) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
