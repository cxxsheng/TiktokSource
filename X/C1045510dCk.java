package X;

import com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045510dCk extends AbstractC1045550dCo {
    public final CommentRoot<?> LIZIZ;
    public final CommentPublishTipsItem LIZJ;

    public C1045510dCk() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1045510dCk(CommentRoot commentRoot, CommentPublishTipsItem tipsItem) {
        super(null);
        Intrinsics.checkNotNullParameter(tipsItem, "tipsItem");
        this.LIZIZ = commentRoot;
        this.LIZJ = tipsItem;
    }
}
