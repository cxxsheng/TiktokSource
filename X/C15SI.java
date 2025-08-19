package X;

import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.shopping.anchorv3.comment.LoadState;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15SI, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SI {
    public final List<CommentNodeVO> LIZ;
    public final boolean LIZIZ;
    public final LoadState LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final PromotionProductCommentSurveyDTO LJFF;
    public final Map<String, String> LJI;
    public final long LJII;

    public C15SI(List commentNodeList, boolean z, LoadState commentListLoadState, int i, CommentRefreshFrom refreshFrom, boolean z2, int i2, PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO, long j, int i3) {
        commentNodeList = (i3 & 1) != 0 ? new ArrayList() : commentNodeList;
        z = (i3 & 2) != 0 ? false : z;
        commentListLoadState = (i3 & 8) != 0 ? LoadState.RESET : commentListLoadState;
        refreshFrom = (i3 & 32) != 0 ? CommentRefreshFrom.OTHER : refreshFrom;
        z2 = (i3 & 64) != 0 ? true : z2;
        i2 = (i3 & 128) != 0 ? -1 : i2;
        promotionProductCommentSurveyDTO = (i3 & 256) != 0 ? null : promotionProductCommentSurveyDTO;
        j = (i3 & 1024) != 0 ? 0L : j;
        Intrinsics.checkNotNullParameter(commentNodeList, "commentNodeList");
        Intrinsics.checkNotNullParameter(commentListLoadState, "commentListLoadState");
        Intrinsics.checkNotNullParameter(refreshFrom, "refreshFrom");
        this.LIZ = commentNodeList;
        this.LIZIZ = z;
        this.LIZJ = commentListLoadState;
        this.LIZLLL = z2;
        this.LJ = i2;
        this.LJFF = promotionProductCommentSurveyDTO;
        this.LJI = null;
        this.LJII = j;
    }
}
