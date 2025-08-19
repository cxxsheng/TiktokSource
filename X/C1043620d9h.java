package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "使用 CommentUserDigg")
/* renamed from: X.0d9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043620d9h extends AbstractC1043660d9l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1043620d9h(Comment comment, Object obj) {
        super(comment, obj, null);
        Intrinsics.checkNotNullParameter(comment, "comment");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1043620d9h(Comment comment, Object obj, String str) {
        super(comment, obj, str);
        Intrinsics.checkNotNullParameter(comment, "comment");
    }
}
