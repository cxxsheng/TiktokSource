package X;

import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* renamed from: X.0dRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1054920dRv extends InterfaceC2238708j8<C21629419e5> {
    Object Em();

    CommentRoot<?> LJIIJJI();

    VideoCommentPageParam ZA();

    void a9(int i);

    boolean fB();

    String getEventType();

    AbstractC1054300dQv getPublishService();

    Comment getReplyComment();

    FeedParam h8();

    @Override // X.InterfaceC2238708j8
    /* synthetic */ void onInternalEvent(C21629419e5 c21629419e5);

    BravoInputConfig vb();
}
