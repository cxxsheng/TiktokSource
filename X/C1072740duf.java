package X;

import androidx.fragment.app.FragmentActivity;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoComment;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoCommentExtKt;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0duf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072740duf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(VideoItemParams videoItemParams, FragmentActivity fragmentActivity, Function1 panelDismissCallback) {
        Long lValueOf;
        String aid;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(panelDismissCallback, "panelDismissCallback");
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJLLJ();
        Aweme aweme = videoItemParams.getAweme();
        User author = null;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics.getCommentCount());
        } else {
            lValueOf = null;
        }
        C1072730due c1072730due = new C1072730due(CommentListScene.CHAPTER, NullableExtensionsKt.LIZIZ(lValueOf));
        c1072730due.LIZLLL.LJIIL = 1;
        C1072760duh c1072760duh = c1072730due.LJ;
        c1072760duh.LIZ = "click_comment_button";
        c1072760duh.LJIJ = "chapter_content_pg";
        C1072770dui c1072770dui = c1072730due.LJFF;
        c1072770dui.LIZIZ("chapter_content_pg", "enter_method");
        c1072770dui.LIZ = videoItemParams.getPageType();
        c1072770dui.LJIIIIZZ = true;
        CommonFeedServiceImpl.LJJJ().LJIJJLI(fragmentActivity, videoItemParams, videoItemParams.getAweme(), c1072730due, null, true);
        BravoCommentConfig bravoCommentConfigLIZIZ = c1072730due.LIZIZ();
        C1058930dYO c1058930dYOLIZ = c1072730due.LJI.LIZ();
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        String eventType = videoItemParams.getEventType();
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 != null) {
            author = aweme3.getAuthor();
        }
        BravoConfig bravoConfig = new BravoConfig("0", aid, eventType, author, videoItemParams.getAweme(), c1058930dYOLIZ.LIZ, null, 64);
        CommentServiceImpl.LLLL().LJJIJIIJI(fragmentActivity, C1056220dU1.LIZ(bravoCommentConfigLIZIZ, videoItemParams.getAweme(), bravoConfig, false));
        C1289590jYQ.LJII();
        BravoCommentExtKt.LIZ(BravoComment.Companion.get().createCommentController(), fragmentActivity, bravoConfig, bravoCommentConfigLIZIZ, c1058930dYOLIZ).LIZIZ().LIZ(panelDismissCallback);
    }
}
