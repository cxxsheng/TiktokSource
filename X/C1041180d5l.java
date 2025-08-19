package X;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0d5l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041180d5l {
    public final Comment LIZ;
    public final String LIZIZ;
    public final CommentTextView LIZJ;
    public final int LIZLLL;
    public final List<TextExtraStruct> LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final CommentItemViewState LJIIIZ;
    public final float LJIIJ;
    public boolean LJIIJJI;

    public static boolean LIZ(String str) {
        int i;
        int length;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, '\n', false, 2, (Object) null)) {
            return false;
        }
        int i2 = C1071430dsY.LIZ[LargeFontModeService.LIZ().getFontMode().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        i = 15;
                    } else {
                        i = 13;
                    }
                } else {
                    i = 12;
                }
            } else {
                i = 11;
            }
        } else {
            i = 8;
        }
        int iLIZ = i * (C1038510d1S.LIZ() - 1);
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        if (length < iLIZ) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(boolean z) {
        StaticLayout staticLayoutLIZ;
        Comment comment = this.LIZ;
        if (comment != null && this.LIZIZ != null && this.LIZJ != null) {
            CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
            if (commentViewHolderParam != null && commentViewHolderParam.isLongComment() != null) {
                return;
            }
            boolean z2 = true;
            if ((LIZ(this.LIZIZ) && !z) || (staticLayoutLIZ = C1CNU.LIZ(this.LIZ, this.LIZJ, this.LIZIZ, this.LIZLLL, 15.0f)) == null) {
                return;
            }
            List list = this.LJ;
            if (this.LIZ != null && this.LIZIZ != null && this.LIZJ != null) {
                if (staticLayoutLIZ.getLineCount() <= C1038510d1S.LIZ()) {
                    int lineCount = staticLayoutLIZ.getLineCount();
                    int i = this.LJII;
                    if (lineCount <= i || i <= 0) {
                        CommentViewHolderParam commentViewHolderParam2 = this.LIZ.getCommentViewHolderParam();
                        if (commentViewHolderParam2 != null) {
                            commentViewHolderParam2.setLongComment(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                }
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(UnitUtils.dp2px(C1042140d7J.LIZ));
                if (MathKt__MathJVMKt.roundToInt(staticLayoutLIZ.getLineRight(staticLayoutLIZ.getLineCount() - 1) + textPaint.measureText("  收起 ")) < this.LIZLLL) {
                    z2 = false;
                }
                CommentViewHolderParam commentViewHolderParam3 = this.LIZ.getCommentViewHolderParam();
                if (commentViewHolderParam3 != null) {
                    float f = this.LJIIJ;
                    int iLIZ = this.LJII;
                    if (iLIZ <= 0) {
                        iLIZ = C1038510d1S.LIZ();
                    }
                    commentViewHolderParam3.setTruncatedText(LIZJ(staticLayoutLIZ, f, iLIZ, "... 展开 ", list));
                    commentViewHolderParam3.setLongComment(Boolean.TRUE);
                    commentViewHolderParam3.setSingleLineFold(Boolean.valueOf(z2));
                }
                CommentViewHolderParam commentViewHolderParam4 = this.LIZ.getCommentViewHolderParam();
                if (commentViewHolderParam4 != null) {
                    Boolean boolValueOf = Boolean.valueOf(this.LJIIJJI);
                    Boolean bool = Boolean.FALSE;
                    if (Intrinsics.areEqual(boolValueOf, bool)) {
                        commentViewHolderParam4.setFolded(bool);
                        return;
                    }
                    Boolean forceFolded = commentViewHolderParam4.getForceFolded();
                    if (forceFolded == null) {
                        forceFolded = Boolean.valueOf(TextUtils.isEmpty(this.LIZ.getFakeId()));
                    }
                    commentViewHolderParam4.setFolded(forceFolded);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ(android.text.Layout r8, float r9, int r10, java.lang.String r11, java.util.List r12) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1041180d5l.LIZJ(android.text.Layout, float, int, java.lang.String, java.util.List):java.lang.String");
    }

    public C1041180d5l(Comment comment, String str, CommentTextView commentTextView, int i, List list, boolean z, boolean z2, int i2, boolean z3, CommentItemViewState commentItemViewState, int i3) {
        float desiredWidth;
        TextPaint paint;
        list = (i3 & 32) != 0 ? null : list;
        z = (i3 & 64) != 0 ? false : z;
        z2 = (i3 & 128) != 0 ? false : z2;
        i2 = (i3 & 256) != 0 ? 0 : i2;
        z3 = (i3 & 512) != 0 ? false : z3;
        commentItemViewState = (i3 & 1024) != 0 ? null : commentItemViewState;
        this.LIZ = comment;
        this.LIZIZ = str;
        this.LIZJ = commentTextView;
        this.LIZLLL = i;
        this.LJ = list;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = i2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = commentItemViewState;
        if (commentTextView != null && (paint = commentTextView.getPaint()) != null) {
            desiredWidth = Layout.getDesiredWidth("... 展开 ", paint);
        } else {
            desiredWidth = 0.0f;
        }
        this.LJIIJ = desiredWidth;
        this.LJIIJJI = true;
    }
}
