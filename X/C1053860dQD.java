package X;

import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.HeaderConfig;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dQD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053860dQD {
    @JvmStatic
    public static boolean LIZ(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot) {
        if (videoCommentPageParam == null) {
            return true;
        }
        if (videoCommentPageParam.getHideHeaderLayout()) {
            return false;
        }
        if (videoCommentPageParam.getWithStingType() == null || C1052020dNF.LJIIIIZZ(commentRoot) == HeaderConfig.NO_HEADER) {
            return true;
        }
        return false;
    }
}
