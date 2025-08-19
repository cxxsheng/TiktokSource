package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dKZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050360dKZ {
    public static final String LIZIZ(C1050350dKY c1050350dKY) {
        String str;
        String str2 = c1050350dKY.LJIJ;
        CommentRoot<?> commentRoot = c1050350dKY.LIZLLL;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, "177");
        Object obj = "0";
        if (zAreEqual) {
            Comment comment = c1050350dKY.LIZIZ;
            if (comment == null) {
                return "0";
            }
            Object groupId = comment.getGroupId();
            if (groupId != null) {
                obj = groupId;
            }
            return obj.toString();
        }
        if (str2 == null || str2.length() == 0) {
            CommentRoot<?> commentRoot2 = c1050350dKY.LIZLLL;
            if (commentRoot2 != null) {
                return C1052020dNF.LJII(commentRoot2);
            }
            String str3 = c1050350dKY.LJ;
            if (str3 == null) {
                return "0";
            }
            return str3;
        }
        return str2;
    }

    public static final String LIZ(C1050350dKY c1050350dKY) {
        String str;
        String str2 = c1050350dKY.LJIJI;
        CommentRoot<?> commentRoot = c1050350dKY.LIZLLL;
        String string = null;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "177")) {
            Comment comment = c1050350dKY.LIZIZ;
            Comment commentLIZLLL = C1047880dGZ.LIZLLL(comment, c1050350dKY.LIZLLL);
            if (commentLIZLLL != null) {
                if (Intrinsics.areEqual(String.valueOf(commentLIZLLL.getServiceId()), "0")) {
                    return "0";
                }
                return ProfileManager.VERSION;
            }
            if (comment != null) {
                string = Integer.valueOf(comment.getServiceId()).toString();
            }
            if (Intrinsics.areEqual(string, "0")) {
                return "0";
            }
            return ProfileManager.VERSION;
        }
        if (str2 == null || str2.length() == 0) {
            CommentRoot<?> commentRoot2 = c1050350dKY.LIZLLL;
            if (commentRoot2 != null) {
                return C1052020dNF.LJI(commentRoot2);
            }
            String str3 = c1050350dKY.LJI;
            if (str3 == null) {
                return "0";
            }
            return str3;
        }
        return str2;
    }

    public static final String LIZJ(C1050350dKY c1050350dKY) {
        String str;
        Integer numValueOf;
        CommentRoot<?> commentRoot = c1050350dKY.LIZLLL;
        Integer numValueOf2 = null;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "177")) {
            Comment comment = c1050350dKY.LIZIZ;
            if (C1047880dGZ.LIZLLL(comment, c1050350dKY.LIZLLL) == null) {
                if (comment != null) {
                    numValueOf = Integer.valueOf(comment.getServiceId());
                } else {
                    numValueOf = null;
                }
                if (Intrinsics.areEqual(String.valueOf(numValueOf), "1201")) {
                    if (comment != null) {
                        numValueOf2 = Integer.valueOf(comment.getServiceId());
                    }
                    return String.valueOf(numValueOf2);
                }
            }
            return null;
        }
        return c1050350dKY.LJIIZILJ;
    }

    public static final String LIZLLL(C1050350dKY c1050350dKY) {
        String str;
        String str2 = c1050350dKY.LJFF;
        CommentRoot<?> commentRoot = c1050350dKY.LIZLLL;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "177")) {
            Comment comment = c1050350dKY.LIZIZ;
            if (comment == null) {
                if (str2 == null) {
                    return "0";
                }
                return str2;
            }
            Comment commentLIZLLL = C1047880dGZ.LIZLLL(comment, c1050350dKY.LIZLLL);
            if (commentLIZLLL != null) {
                return String.valueOf(commentLIZLLL.getServiceId());
            }
            return String.valueOf(comment.getServiceId());
        }
        if (CommentFeatureSettingsForCommentMerge.LIZ() && str2 != null && str2.length() != 0) {
            return str2;
        }
        CommentRoot<?> commentRoot2 = c1050350dKY.LIZLLL;
        if (commentRoot2 != null) {
            return C1052020dNF.LJIIJJI(commentRoot2);
        }
        if (c1050350dKY.LJFF == null || str2 == null) {
            return "0";
        }
        return str2;
    }
}
