package X;

import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846410X2e {
    public static final boolean LIZIZ(CommentColorMode commentColorMode) {
        Intrinsics.checkNotNullParameter(commentColorMode, "<this>");
        if (commentColorMode == CommentColorMode.MODE_DARK) {
            return true;
        }
        return false;
    }

    public static final int LIZ(CommentColorMode commentColorMode) {
        Intrinsics.checkNotNullParameter(commentColorMode, "<this>");
        int i = C846400X2d.LIZ[commentColorMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            if (i == 3) {
                return 2;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 0;
    }
}
