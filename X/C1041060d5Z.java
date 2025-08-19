package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d5Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1041060d5Z extends AbstractC1041000d5T {
    public final double LIZIZ;
    public final int LIZJ = 103;

    public String LJFF() {
        return "展开 ";
    }

    @Override // X.AbstractC1041000d5T
    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C1041060d5Z(double d) {
        this.LIZIZ = d;
    }

    @Override // X.AbstractC1041000d5T
    public final boolean LIZIZ(Comment comment) {
        Boolean boolIsFolded;
        Intrinsics.checkNotNullParameter(comment, "comment");
        CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
        if (commentViewHolderParam != null && (boolIsFolded = commentViewHolderParam.isFolded()) != null) {
            return boolIsFolded.booleanValue();
        }
        return false;
    }

    public Function0<Unit> LJ(Comment comment, CommentItemViewState commentItemViewState) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
        if (commentViewHolderParam != null) {
            return commentViewHolderParam.LIZLLL();
        }
        return null;
    }

    @Override // X.AbstractC1041000d5T
    public final int LIZ(Comment comment, List<TextExtraStruct> textExtraStructs, int i, CommentColorMode colorMode, CommentItemViewState commentItemViewState) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(textExtraStructs, "textExtraStructs");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        if (C1041280d5v.LJFF(colorMode)) {
            iLIZ = C1043930dAC.LIZ(R.color.__res_0x7f060198);
        } else if (C1041280d5v.LIZLLL(colorMode)) {
            iLIZ = C1043930dAC.LIZ(R.color.__res_0x7f060097);
        } else {
            iLIZ = C1043930dAC.LIZ(R.color.TextReverse3);
        }
        TextExtraStruct textExtraStruct = new TextExtraStruct();
        textExtraStruct.setType(65281);
        textExtraStruct.setCustomSpan(new C1367005Gn(UnitUtils.dp2px(this.LIZIZ), iLIZ, LJ(comment, commentItemViewState)));
        textExtraStruct.setStart(i - LJFF().length());
        textExtraStruct.setEnd(i);
        textExtraStructs.add(textExtraStruct);
        return textExtraStruct.getEnd();
    }
}
