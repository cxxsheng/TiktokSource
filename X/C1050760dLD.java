package X;

import com.ss.android.ugc.aweme.comment.model.Comment;

/* renamed from: X.0dLD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050760dLD {
    public static boolean LIZIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 228 || num.intValue() == 224 || num.intValue() == 229 || num.intValue() == 225) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(Comment comment, boolean z) {
        Integer numValueOf;
        if (comment != null) {
            numValueOf = Integer.valueOf(comment.getCommentType());
        } else {
            numValueOf = null;
        }
        boolean zLIZIZ = LIZIZ(numValueOf);
        if (!z && !zLIZIZ && !C1059240dYt.LIZ()) {
            return true;
        }
        return false;
    }
}
