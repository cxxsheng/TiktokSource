package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import java.util.HashMap;

/* renamed from: X.0dBC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044550dBC {
    public static final boolean LIZ(Comment comment) {
        if (comment == null) {
            return true;
        }
        if (comment.getCommentType() != 224 && comment.getCommentType() != 225) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(Comment comment) {
        if (!CommentFeatureSettingsForPublishTips.LIZ() || !LIZ(comment) || comment == null) {
            return false;
        }
        C1047170dFQ c1047170dFQ = (C1047170dFQ) ((HashMap) C1047160dFP.LIZJ).get(comment.getFakeId());
        if (c1047170dFQ == null || c1047170dFQ.LJI != 3002575) {
            return false;
        }
        return true;
    }
}
