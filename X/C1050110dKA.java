package X;

import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dKA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050110dKA {
    public final ICommentInputManager LIZ;

    public C1050110dKA(ICommentInputManager iCommentInputManager) {
        this.LIZ = iCommentInputManager;
    }

    public final void LIZ(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        ICommentInputManager iCommentInputManager = this.LIZ;
        if (iCommentInputManager != null) {
            iCommentInputManager.t(comment);
        }
    }
}
