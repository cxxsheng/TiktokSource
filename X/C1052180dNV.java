package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0dNV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052180dNV {
    public static Aweme LIZ;
    public static VideoCommentPageParam LIZIZ;
    public static Comment LIZJ;
    public static int LIZLLL;
    public static boolean LJ = true;
    public static String LJFF;

    public static void LIZ(VideoCommentPageParam videoCommentPageParam, Aweme aweme, String str) {
        boolean z;
        CommentListPanelConfig commentListPanelConfig;
        LIZ = aweme;
        LIZJ = null;
        LIZIZ = videoCommentPageParam;
        if (videoCommentPageParam != null && (commentListPanelConfig = videoCommentPageParam.getCommentListPanelConfig()) != null && !commentListPanelConfig.isCanItemLongClick()) {
            z = true;
        } else {
            z = false;
        }
        LJ = !z;
        LJFF = str;
    }
}
