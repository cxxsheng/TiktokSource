package X;

import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter;

/* renamed from: X.0dv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072960dv1 extends OnKeyBoardService {
    public final /* synthetic */ MentionFeedBottomCommentBasePresenter LIZ;

    public C1072960dv1(MentionFeedBottomCommentBasePresenter mentionFeedBottomCommentBasePresenter) {
        this.LIZ = mentionFeedBottomCommentBasePresenter;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
    public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) {
        MentionFeedBottomCommentBasePresenter mentionFeedBottomCommentBasePresenter;
        if (bool != null && (mentionFeedBottomCommentBasePresenter = this.LIZ) != null) {
            bool.booleanValue();
            mentionFeedBottomCommentBasePresenter.b0();
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
    public final void LJ(boolean z, CommentMobParameters commentMobParameters) {
        String str;
        MentionFeedBottomCommentBasePresenter mentionFeedBottomCommentBasePresenter = this.LIZ;
        if (mentionFeedBottomCommentBasePresenter != null) {
            C1072910duw c1072910duw = mentionFeedBottomCommentBasePresenter.f;
            if (c1072910duw != null) {
                if (c1072910duw.o) {
                    str = "mention_feed_bubble";
                } else {
                    str = "mention_feed_bottom_reply_bar";
                }
                c1072910duw.n = str;
            }
            mentionFeedBottomCommentBasePresenter.f.o = false;
            mentionFeedBottomCommentBasePresenter.X();
        }
    }
}
