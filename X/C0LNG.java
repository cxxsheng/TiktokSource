package X;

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
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LNG, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LNG {
    public static final void LIZ(BaseListFragmentPanel baseListFragmentPanel, C2079007yT params, Function1<? super C1072730due, Unit> function1) {
        Long lValueOf;
        String aid;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(baseListFragmentPanel, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        CommentListScene commentListScene = params.LIZIZ;
        Aweme aweme = params.LIZ;
        User author = null;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics.getCommentCount());
        } else {
            lValueOf = null;
        }
        C1072730due c1072730due = new C1072730due(commentListScene, NullableExtensionsKt.LIZIZ(lValueOf));
        C0LNF c0lnf = c1072730due.LIZLLL;
        c0lnf.LJIIL = params.LJFF;
        c0lnf.LJIJJ = params.LJ;
        c1072730due.LJFF.LIZ = params.LIZJ;
        c1072730due.LJ.LJIJ = params.LIZLLL;
        FeedCommentDialogParam.LIZJ(baseListFragmentPanel.getFragment(), baseListFragmentPanel, params.LIZ, c1072730due, params.LIZJ, params.LJIIIIZZ, true);
        function1.invoke(c1072730due);
        BravoCommentConfig bravoCommentConfigLIZIZ = c1072730due.LIZIZ();
        C1058930dYO c1058930dYOLIZ = c1072730due.LJI.LIZ();
        Aweme aweme2 = params.LIZ;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        String eventType = params.LJI;
        if (eventType == null) {
            eventType = baseListFragmentPanel.getEventType();
        }
        Aweme aweme3 = params.LIZ;
        if (aweme3 != null) {
            author = aweme3.getAuthor();
        }
        BravoConfig bravoConfig = new BravoConfig("0", aid, eventType, author, params.LIZ, c1058930dYOLIZ.LIZ, null, 64);
        if (params.LJII) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJIJIIJI(baseListFragmentPanel.getActivity(), C1056220dU1.LIZ(bravoCommentConfigLIZIZ, params.LIZ, bravoConfig, false));
        }
        BravoCommentExtKt.LIZ(BravoComment.Companion.get().createCommentController(), baseListFragmentPanel.getActivity(), bravoConfig, bravoCommentConfigLIZIZ, c1058930dYOLIZ);
    }
}
