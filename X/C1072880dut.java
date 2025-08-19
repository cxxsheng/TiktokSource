package X;

import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072880dut extends AbstractC1054300dQv {
    public final /* synthetic */ MentionFeedBottomCommentBasePresenter LIZ;

    public C1072880dut(MentionFeedBottomCommentBasePresenter mentionFeedBottomCommentBasePresenter) {
        this.LIZ = mentionFeedBottomCommentBasePresenter;
    }

    @Override // X.AbstractC1054300dQv
    public final void LIZIZ(PublishMobParam param) {
        Aweme awemeLIZ;
        String string;
        Intrinsics.checkNotNullParameter(param, "param");
        MentionFeedBottomCommentBasePresenter mentionFeedBottomCommentBasePresenter = this.LIZ;
        if (mentionFeedBottomCommentBasePresenter != null) {
            C1072920dux value = mentionFeedBottomCommentBasePresenter.f.a.getValue();
            String string2 = null;
            if (value != null) {
                awemeLIZ = value.LIZ();
            } else {
                awemeLIZ = null;
            }
            param.LJ = awemeLIZ;
            param.LJIIJJI = "message";
            param.LJJL = "at";
            param.LJJLIIIJ = mentionFeedBottomCommentBasePresenter.f.n;
            Map<String, String> map = param.LJJZ;
            User userLIZJ = C10W6.LIZJ();
            if (userLIZJ == null || (string = Integer.valueOf(userLIZJ.getFollowStatus()).toString()) == null) {
                string = "0";
            }
            map.put("reply_relation_tag", string);
            Long l = param.LJJIJ;
            if (l != null) {
                string2 = l.toString();
            }
            map.put("emoji_id", string2);
        }
    }

    @Override // X.AbstractC1054300dQv
    public final void LJFF(CommentResponse commentResponse) {
        Aweme aweme;
        String authorUid;
        MentionFeedBottomCommentBasePresenter mentionFeedBottomCommentBasePresenter = this.LIZ;
        if (mentionFeedBottomCommentBasePresenter != null) {
            Comment comment = commentResponse.comment;
            DmtToast.makeNeutralToast(mentionFeedBottomCommentBasePresenter.getFeedContext().getActivityP(), R.string.__res_0x7f11bbe9, 0).show();
            C1072910duw c1072910duw = mentionFeedBottomCommentBasePresenter.f;
            if (c1072910duw != null && comment != null) {
                String awemeId = comment.getAwemeId();
                String str = "";
                if (awemeId == null) {
                    awemeId = "";
                }
                if (C1020003s3.LIZIZ(comment.getReplyToUserId()) ? !((aweme = (Aweme) ((LinkedHashMap) c1072910duw.e).get(awemeId)) == null || (authorUid = aweme.getAuthorUid()) == null) : (authorUid = comment.getReplyToUserId()) != null) {
                    str = authorUid;
                }
                c1072910duw.Zk1(null, awemeId, str, false, null);
            }
        }
    }
}
