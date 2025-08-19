package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047080dFH {
    public static Integer LIZ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return 1;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return 0;
        }
        return null;
    }

    @JvmStatic
    public static final void LIZIZ(C1047070dFG param) {
        String str;
        String str2;
        String uid;
        String strLJIILJJIL;
        User userLIZIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        long j = param.LIZLLL;
        long j2 = param.LJ;
        if (j == j2) {
            return;
        }
        if (j > j2) {
            str = "less";
        } else {
            str = "more";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", param.LIZJ);
        CommentRoot<?> commentRoot = param.LIZIZ;
        Object objValueOf = null;
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        CommentRoot<?> commentRoot2 = param.LIZIZ;
        if (commentRoot2 != null && (userLIZIZ = commentRoot2.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        CommentRoot<?> commentRoot3 = param.LIZIZ;
        if (commentRoot3 != null && commentRoot3.LIZIZ() != null) {
            strLJIILJJIL = C1044620dBJ.LJIILJJIL(param.LIZIZ);
        } else {
            strLJIILJJIL = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_author", strLJIILJJIL);
        eventMapBuilderNewBuilder.appendParam("type", param.LIZ);
        eventMapBuilderNewBuilder.appendParam("comment_count_expect", param.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("comment_count_real", param.LJ);
        eventMapBuilderNewBuilder.appendParam("compare", str);
        eventMapBuilderNewBuilder.appendParam("is_fix_total", Intrinsics.areEqual(param.LJFF, Boolean.TRUE) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_aweme", C1052020dNF.LJIILL(param.LIZIZ) ? 1 : 0);
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(param.LIZIZ);
        if (awemeLIZIZ != null) {
            objValueOf = Integer.valueOf(awemeLIZIZ.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", objValueOf);
        eventMapBuilderNewBuilder.appendParam("first_level_comment_count", param.LJI);
        eventMapBuilderNewBuilder.appendParam("has_fold_first_level_comment", LIZ(param.LJII));
        eventMapBuilderNewBuilder.appendParam("is_fullpage", LIZ(param.LJIIIIZZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_count_mismatch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentCountsFixStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentCountsFixStatistics", "mobCommentCountMismatch", "(Lcom/ss/android/ugc/aweme/comment/statistics/CommentCountMobParam;)V", ProfileManager.VERSION);
    }
}
