package X;

import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035680cwt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Comment comment, VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot, String clickAreaType) {
        C1035670cws c1035670cwsLIZIZ;
        Intrinsics.checkNotNullParameter(clickAreaType, "clickAreaType");
        if (comment == null || !CommentFeatureSettingsForCommentMerge.LIZ()) {
            return;
        }
        InterfaceC1035860cxB interfaceC1035860cxBLIZIZ = CommentListMergeManager.LIZIZ(comment);
        if (interfaceC1035860cxBLIZIZ != null && !interfaceC1035860cxBLIZIZ.LIZJ(comment)) {
            return;
        }
        String enterFrom = null;
        if (videoCommentPageParam != null) {
            enterFrom = videoCommentPageParam.getEnterFrom();
        }
        C1032040cr1 c1032040cr1 = new C1032040cr1(enterFrom, comment, commentRoot, videoCommentPageParam, 0);
        if (interfaceC1035860cxBLIZIZ != null && (c1035670cwsLIZIZ = interfaceC1035860cxBLIZIZ.LIZIZ()) != null && c1035670cwsLIZIZ.LIZ(c1032040cr1)) {
            c1035670cwsLIZIZ.LIZIZ(clickAreaType, c1032040cr1);
        }
    }
}
