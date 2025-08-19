package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.ToolTipInfoStruct;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;

/* renamed from: X.0dB7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044500dB7 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(CommentResponse commentResponse, Comment comment) {
        ToolTipInfoStruct toolTipInfoStructLJLIIL;
        ToolTipInfoStruct toolTipInfoStructLJLIIL2;
        ToolTipInfoStruct toolTipInfoStructLJLIIL3;
        if (commentResponse == null) {
            return false;
        }
        if (comment == null) {
            comment = commentResponse.comment;
        }
        if (!CommentFeatureSettingsForPublishTips.LIZ() || commentResponse.LJLIIL() == null || (toolTipInfoStructLJLIIL = commentResponse.LJLIIL()) == null || toolTipInfoStructLJLIIL.LIZIZ() == null || (toolTipInfoStructLJLIIL2 = commentResponse.LJLIIL()) == null || toolTipInfoStructLJLIIL2.LIZ() == null || (toolTipInfoStructLJLIIL3 = commentResponse.LJLIIL()) == null || toolTipInfoStructLJLIIL3.LIZJ() == null || !C1044550dBC.LIZ(comment)) {
            return false;
        }
        return true;
    }
}
