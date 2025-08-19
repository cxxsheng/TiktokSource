package X;

import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.0dOF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052640dOF {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(boolean z, int i, Comment comment) {
        InterfaceC1035860cxB interfaceC1035860cxBLIZIZ;
        C960060ayv c960060ayvConfig;
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (CommentFeatureSettingsForCommentMerge.LIZ() && CommentListMergeManager.LJ(comment) && (interfaceC1035860cxBLIZIZ = CommentListMergeManager.LIZIZ(comment)) != null && (c960060ayvConfig = interfaceC1035860cxBLIZIZ.config()) != null && (numValueOf = Integer.valueOf(c960060ayvConfig.LIZIZ)) != null) {
            return numValueOf.intValue();
        }
        if (i <= 0) {
            User userLIZJ = C10W6.LIZJ();
            if (userLIZJ != null) {
                numValueOf2 = Integer.valueOf(userLIZJ.commentInputCountLimit);
            }
            if (z) {
                return 100;
            }
            if (numValueOf2 != null && numValueOf2.intValue() != 0) {
                return numValueOf2.intValue();
            }
            return LivePhotoEditExperiments.DEFAULT;
        }
        return i;
    }
}
