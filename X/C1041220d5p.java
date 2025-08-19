package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.text.StaticLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.commentfeed.ScrollableCommentTextView;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentFoldAnimationUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedLongDescAnimator;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0d5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041220d5p extends AbstractC1042020d77 {
    public final CommentColorMode LJ;
    public final int LJFF;
    public final int LJI;
    public final boolean LJII;
    public final double LJIIIIZZ;
    public final int LJIIIZ;
    public int LJIIJ;

    @Override // X.AbstractC1042020d77
    public final void LJI() {
        boolean zAreEqual;
        String uid;
        String uid2;
        CommentViewHolderParam commentViewHolderParam;
        CommentViewHolderParam commentViewHolderParam2 = this.LIZIZ.getCommentViewHolderParam();
        if (commentViewHolderParam2 != null) {
            commentViewHolderParam2.setFolded(Boolean.FALSE);
            commentViewHolderParam2.setOnSpanClick(new ALambdaS855S0100000_24(this, 328));
        }
        LJIIIZ(false);
        User userLIZJ = C10W6.LIZJ();
        Comment comment = this.LIZIZ;
        String authorUid = this.LIZLLL.getAuthorUid();
        String groupId = this.LIZLLL.getGroupId();
        if (comment != null && (commentViewHolderParam = comment.getCommentViewHolderParam()) != null) {
            zAreEqual = Intrinsics.areEqual(commentViewHolderParam.isFolded(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        String cid = null;
        if (zAreEqual) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (userLIZJ != null) {
                uid2 = userLIZJ.getUid();
            } else {
                uid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("user_id", uid2);
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            eventMapBuilderNewBuilder.appendParam("comment_id", comment.getCid());
            eventMapBuilderNewBuilder.appendParam("group_id", groupId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_show_less_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "sendCommentShowLessButtonShowEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
        StaticLayout staticLayoutLIZ = C1CNU.LIZ(this.LIZIZ, this.LIZ, C1042140d7J.LJI(this.LIZIZ, false, false, false, false), this.LJIIJ, 15.0f);
        if (staticLayoutLIZ != null) {
            int height = (staticLayoutLIZ.getHeight() / staticLayoutLIZ.getLineCount()) * 4;
            FeedLongDescAnimator feedLongDescAnimator = FeedLongDescAnimator.INSTANCE;
            Lazy lazy = CommentFoldAnimationUtil.LIZ;
            CommentTextView commentTextView = this.LIZ;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(CommentFoldAnimationUtil.LIZ(commentTextView, commentTextView.getHeight(), Math.min(staticLayoutLIZ.getHeight(), height), new AnimatorListenerAdapter() { // from class: X.0d5q
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZ.setClickable(false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZ.setClickable(true);
                    TimonTransmit.android_animation_Animator_removeListener(animation, this);
                }
            }));
            feedLongDescAnimator.getClass();
            FeedLongDescAnimator.LIZ(listListOf, null);
        }
        User userLIZJ2 = C10W6.LIZJ();
        Comment comment2 = this.LIZIZ;
        String authorUid2 = this.LIZLLL.getAuthorUid();
        String groupId2 = this.LIZLLL.getGroupId();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (userLIZJ2 != null) {
            uid = userLIZJ2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder2.appendParam("user_id", uid);
        eventMapBuilderNewBuilder2.appendParam("author_id", authorUid2);
        if (comment2 != null) {
            cid = comment2.getCid();
        }
        eventMapBuilderNewBuilder2.appendParam("comment_id", cid);
        eventMapBuilderNewBuilder2.appendParam("group_id", groupId2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_show_more_button_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "sendCommentShowMoreButtonClickEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/String;)V", "0");
        LIZ("commentfeed_longtext_unfold_tap", false);
        CommentRoot<?> commentRoot = this.LIZJ;
        if (commentRoot.LIZJ instanceof Aweme) {
            C1048920dIF.LIZIZ(this.LIZIZ, C1052020dNF.LIZIZ(commentRoot), "click_show_more");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1041220d5p(ScrollableCommentTextView view, Comment comment, CommentRoot commentRoot, VideoCommentPageParam pageParams) {
        super(view, comment, commentRoot, pageParams);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(commentRoot, "commentRoot");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        this.LJ = CommentColorMode.MODE_DARK;
        this.LJFF = R.color.Secondary;
        this.LJI = 2;
        this.LJII = true;
        this.LJIIIIZZ = C1038500d1R.LIZIZ(15.0f);
        this.LJIIIZ = R.color.__res_0x7f060095;
        this.LJIIJ = UnitUtils.dp2px(303.0d);
    }
}
