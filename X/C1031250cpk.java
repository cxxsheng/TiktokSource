package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0cpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031250cpk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1031980cqv c1031980cqv) {
        String str;
        User userLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c1031980cqv.LIZ);
        CommentRoot<?> commentRoot = c1031980cqv.LIZIZ;
        String uid = null;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        CommentRoot<?> commentRoot2 = c1031980cqv.LIZIZ;
        if (commentRoot2 != null && (userLIZIZ = commentRoot2.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        CommentRoot<?> commentRoot3 = c1031980cqv.LIZIZ;
        if (commentRoot3 != null) {
            commentRoot3.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(c1031980cqv.LIZIZ));
        eventMapBuilderNewBuilder.appendParam("page", c1031980cqv.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_pic_next_step", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentMultipleImagesStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentMultipleImagesStatistics", "commentAlbumNextStepClick", "(Lcom/ss/android/ugc/aweme/comment/statistics/CommentMultipleImagesMobParam;)V", "0");
    }
}
