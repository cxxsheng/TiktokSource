package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060910dba {
    public final FragmentActivity LIZ;
    public final Comment LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final CommentActionParams LJ;
    public final Function1<String, Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1060910dba(FragmentActivity activity, Comment comment, String str, String str2, CommentActionParams actionParams, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        this.LIZ = activity;
        this.LIZIZ = comment;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = actionParams;
        this.LJFF = function1;
    }
}
