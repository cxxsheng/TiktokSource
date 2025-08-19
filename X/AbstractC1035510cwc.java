package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1035510cwc extends AbstractC1035870cxC {
    public C1035830cx8 d;
    public C1035520cwd e;
    public Aweme f;
    public Comment g;
    public Aweme h;

    @Override // X.AbstractC1035870cxC
    public final Aweme T() {
        C1035520cwd c1035520cwd = this.e;
        if (c1035520cwd != null) {
            return c1035520cwd.b;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1035510cwc(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        C1035520cwd c1035520cwd;
        C1035830cx8 c1035830cx8;
        Comment comment;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4 = null;
        if (qModel instanceof C1035520cwd) {
            c1035520cwd = (C1035520cwd) qModel;
        } else {
            c1035520cwd = null;
        }
        this.e = c1035520cwd;
        if (c1035520cwd != null) {
            c1035830cx8 = c1035520cwd.c;
        } else {
            c1035830cx8 = null;
        }
        this.d = c1035830cx8;
        if (c1035520cwd != null && (aweme3 = c1035520cwd.b) != null) {
            comment = aweme3.commentFeedOuterComment;
        } else {
            comment = null;
        }
        this.g = comment;
        if (c1035520cwd != null && (aweme2 = c1035520cwd.b) != null) {
            aweme = aweme2.commentFeedOuterAweme;
        } else {
            aweme = null;
        }
        this.f = aweme;
        if (c1035520cwd != null) {
            aweme4 = c1035520cwd.b;
        }
        this.h = aweme4;
        super.onBind(qModel);
    }
}
