package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentOperationDialogHelper;
import kotlin.jvm.internal.ALambdaS38S0001000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052280dNf extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public CommentOperationDialogHelper a;
    public CommentListOnDeleteListener b;

    public final void Yk1(int i, Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        CommentOperationDialogHelper commentOperationDialogHelper = this.a;
        if (commentOperationDialogHelper != null) {
            commentOperationDialogHelper.LIZJ(comment, false, new ALambdaS38S0001000_24(i, 14));
        }
    }
}
