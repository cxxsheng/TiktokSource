package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.ScreenShootCommentMobParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0dNZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052220dNZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ScreenShootCommentMobParam screenShootCommentMobParam, String str) {
        String authorUid = null;
        if (str == null) {
            Aweme awemeLIZIZ = screenShootCommentMobParam.LIZIZ();
            if (awemeLIZIZ != null) {
                str = awemeLIZIZ.getAid();
            } else {
                str = null;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", screenShootCommentMobParam.LIZLLL());
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        Aweme awemeLIZIZ2 = screenShootCommentMobParam.LIZIZ();
        if (awemeLIZIZ2 != null) {
            authorUid = awemeLIZIZ2.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("ss_id", screenShootCommentMobParam.LJFF());
        eventMapBuilderNewBuilder.appendParam("comment_id", screenShootCommentMobParam.LIZJ());
        eventMapBuilderNewBuilder.appendParam("comment_position", screenShootCommentMobParam.LJ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("screenshoot_click_comment_caught", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.capture.CommentScreenshotMobHelper", "com.ss.android.ugc.aweme.comment.capture.CommentScreenshotMobHelper", "mobScreenShotCaughtComment", "(Lcom/ss/android/ugc/aweme/comment/model/ScreenShootCommentMobParam;Ljava/lang/String;)V", "0");
    }
}
