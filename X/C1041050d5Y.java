package X;

import com.bytedance.memoryx.StringBuilderCache;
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

/* renamed from: X.0d5Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1041050d5Y extends AbstractC1041000d5T {
    public final double LIZIZ;
    public final int LIZJ = 101;

    public String LJ() {
        return "收起 ";
    }

    @Override // X.AbstractC1041000d5T
    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C1041050d5Y(double d) {
        this.LIZIZ = d;
    }

    @Override // X.AbstractC1041000d5T
    public final boolean LIZIZ(Comment comment) {
        boolean zBooleanValue;
        Boolean boolIsFolded;
        Intrinsics.checkNotNullParameter(comment, "comment");
        CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
        if (commentViewHolderParam != null && (boolIsFolded = commentViewHolderParam.isFolded()) != null) {
            zBooleanValue = boolIsFolded.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return !zBooleanValue;
    }

    public Function0<Unit> LJFF(Comment comment, CommentItemViewState commentItemViewState) {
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
        textExtraStruct.setCustomSpan(new C1367005Gn(UnitUtils.dp2px(this.LIZIZ), iLIZ, LJFF(comment, commentItemViewState)));
        textExtraStruct.setStart(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(LJ());
        textExtraStruct.setEnd(i + StringBuilderCache.release(sb).length());
        textExtraStructs.add(textExtraStruct);
        return textExtraStruct.getEnd();
    }
}
