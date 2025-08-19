package X;

import Y.AComparatorS77S0000000_24;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentTranslateParam;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d5Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040970d5Q {
    public final CommentItemViewState LIZ;
    public final Comment LIZIZ;
    public final List<TextExtraStruct> LIZJ;
    public final CommentColorMode LIZLLL;
    public final ArrayList<AbstractC1041000d5T> LJ;
    public int LJFF;

    public C1040970d5Q(CommentItemViewState commentItem, Comment comment, List<TextExtraStruct> textExtraStructs, int i, final String foldText, final String unfoldText, CommentColorMode colorMode, final double d) {
        Intrinsics.checkNotNullParameter(commentItem, "commentItem");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(textExtraStructs, "textExtraStructs");
        Intrinsics.checkNotNullParameter(foldText, "foldText");
        Intrinsics.checkNotNullParameter(unfoldText, "unfoldText");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        this.LIZ = commentItem;
        this.LIZIZ = comment;
        this.LIZJ = textExtraStructs;
        this.LIZLLL = colorMode;
        ArrayList<AbstractC1041000d5T> arrayList = new ArrayList<>();
        this.LJ = arrayList;
        this.LJFF = i;
        arrayList.add(new C1041050d5Y(d, foldText) { // from class: X.0d5S
            public final String LIZLLL;

            @Override // X.C1041050d5Y
            public final String LJ() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC1041000d5T
            public final boolean LIZJ(CommentItemViewState commentItem2) {
                boolean zBooleanValue;
                Intrinsics.checkNotNullParameter(commentItem2, "commentItem");
                Boolean boolLJII = commentItem2.LIZIZ().LJII();
                if (boolLJII != null) {
                    zBooleanValue = boolLJII.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                return !zBooleanValue;
            }

            {
                Intrinsics.checkNotNullParameter(foldText, "foldText");
                this.LIZLLL = foldText;
            }

            @Override // X.C1041050d5Y
            public final Function0<Unit> LJFF(Comment comment2, CommentItemViewState commentItemViewState) {
                CommentTranslateParam commentTranslateParamLIZIZ;
                Intrinsics.checkNotNullParameter(comment2, "comment");
                if (commentItemViewState != null && (commentTranslateParamLIZIZ = commentItemViewState.LIZIZ()) != null) {
                    return commentTranslateParamLIZIZ.LIZIZ();
                }
                return null;
            }
        });
        arrayList.add(new C1041060d5Z(d, unfoldText) { // from class: X.0d5R
            public final String LIZLLL;

            @Override // X.C1041060d5Z
            public final String LJFF() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC1041000d5T
            public final boolean LIZJ(CommentItemViewState commentItem2) {
                Intrinsics.checkNotNullParameter(commentItem2, "commentItem");
                Boolean boolLJII = commentItem2.LIZIZ().LJII();
                if (boolLJII != null) {
                    return boolLJII.booleanValue();
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(unfoldText, "unfoldText");
                this.LIZLLL = unfoldText;
            }

            @Override // X.C1041060d5Z
            public final Function0<Unit> LJ(Comment comment2, CommentItemViewState commentItemViewState) {
                CommentTranslateParam commentTranslateParamLIZIZ;
                Intrinsics.checkNotNullParameter(comment2, "comment");
                if (commentItemViewState != null && (commentTranslateParamLIZIZ = commentItemViewState.LIZIZ()) != null) {
                    return commentTranslateParamLIZIZ.LIZIZ();
                }
                return null;
            }
        });
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS77S0000000_24(11));
        }
    }
}
