package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ddN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062020ddN implements QModel, InterfaceC863880Xnz {
    public final Comment a;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return -1;
    }

    @Override // X.InterfaceC863880Xnz
    public final Comment getComment() {
        return this.a;
    }

    public C1062020ddN(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.a = comment;
    }
}
