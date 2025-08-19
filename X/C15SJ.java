package X;

import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.shopping.anchorv3.comment.LoadState;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15SJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SJ {
    public final List<C0DU7> LIZ;
    public final List<C0DU7> LIZIZ;
    public final List<C0DU7> LIZJ;
    public final boolean LIZLLL;
    public final LoadState LJ;
    public final CommentRefreshFrom LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final PromotionProductCommentSurveyDTO LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Map<String, String> LJIIJ;

    public C15SJ() {
        this(null, null, null, false, null, null, false, false, null, false, 8191);
    }

    public C15SJ(List commentList, List oldMediaCommentList, List newMediaCommentList, boolean z, LoadState commentListLoadState, CommentRefreshFrom refreshFrom, boolean z2, boolean z3, PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO, boolean z4, int i) {
        commentList = (i & 1) != 0 ? new ArrayList() : commentList;
        oldMediaCommentList = (i & 2) != 0 ? new ArrayList() : oldMediaCommentList;
        newMediaCommentList = (i & 4) != 0 ? new ArrayList() : newMediaCommentList;
        z = (i & 8) != 0 ? true : z;
        commentListLoadState = (i & 32) != 0 ? LoadState.RESET : commentListLoadState;
        refreshFrom = (i & 128) != 0 ? CommentRefreshFrom.OTHER : refreshFrom;
        z2 = (i & 256) != 0 ? true : z2;
        z3 = (i & 512) != 0 ? false : z3;
        promotionProductCommentSurveyDTO = (i & 1024) != 0 ? null : promotionProductCommentSurveyDTO;
        z4 = (i & 2048) != 0 ? false : z4;
        Intrinsics.checkNotNullParameter(commentList, "commentList");
        Intrinsics.checkNotNullParameter(oldMediaCommentList, "oldMediaCommentList");
        Intrinsics.checkNotNullParameter(newMediaCommentList, "newMediaCommentList");
        Intrinsics.checkNotNullParameter(commentListLoadState, "commentListLoadState");
        Intrinsics.checkNotNullParameter(refreshFrom, "refreshFrom");
        this.LIZ = commentList;
        this.LIZIZ = oldMediaCommentList;
        this.LIZJ = newMediaCommentList;
        this.LIZLLL = z;
        this.LJ = commentListLoadState;
        this.LJFF = refreshFrom;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = promotionProductCommentSurveyDTO;
        this.LJIIIZ = z4;
        this.LJIIJ = null;
    }
}
