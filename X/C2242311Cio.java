package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.socialnotice.bean.AdditionalComment;
import com.ss.android.ugc.aweme.socialnotice.bean.AdditionalInfo;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1Cio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242311Cio {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJIIIIZZ(BaseNotice baseNotice) {
        if (baseNotice != null && baseNotice.getType() == 31) {
            return true;
        }
        return false;
    }

    public static AdditionalComment LIZ(BaseNotice baseNotice) {
        C2242301Cin c2242301Cin;
        AdditionalInfo additionalInfoLIZJ;
        if (baseNotice != null && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && (additionalInfoLIZJ = c2242301Cin.LIZJ()) != null) {
            return additionalInfoLIZJ.getAdditionalComment();
        }
        return null;
    }

    @JvmStatic
    public static final Aweme LIZIZ(BaseNotice baseNotice) {
        C2242301Cin c2242301Cin;
        CommentNotice commentNoticeLIZLLL = LIZLLL(baseNotice);
        if (commentNoticeLIZLLL != null) {
            return commentNoticeLIZLLL.getAweme();
        }
        if (LJIIIIZZ(baseNotice) && baseNotice != null && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null) {
            return c2242301Cin.getAweme();
        }
        return null;
    }

    @JvmStatic
    public static final Comment LIZJ(BaseNotice baseNotice) {
        AdditionalComment additionalCommentLIZ;
        Comment comment;
        if (baseNotice == null || (additionalCommentLIZ = LIZ(baseNotice)) == null || (comment = additionalCommentLIZ.getComment()) == null) {
            CommentNotice commentNoticeLIZLLL = LIZLLL(baseNotice);
            if (commentNoticeLIZLLL != null) {
                return commentNoticeLIZLLL.getComment();
            }
            return null;
        }
        return comment;
    }

    @JvmStatic
    public static final CommentNotice LIZLLL(BaseNotice baseNotice) {
        CommentNotice commentNoticeLJIIIZ;
        if (baseNotice != null) {
            C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
            if (c2242301Cin == null || (commentNoticeLJIIIZ = c2242301Cin.LJIIIZ()) == null) {
                return baseNotice.getCommentNotice();
            }
            return commentNoticeLJIIIZ;
        }
        return null;
    }

    public static String LJ(BaseNotice baseNotice) {
        int iLJII = LJII(baseNotice);
        if (iLJII != 29) {
            if (iLJII != 30) {
                return "";
            }
            return "negative_comment";
        }
        return "bother_comment";
    }

    @JvmStatic
    public static final String LJFF(BaseNotice baseNotice) {
        CommentNotice commentNoticeLIZLLL = LIZLLL(baseNotice);
        if (commentNoticeLIZLLL != null) {
            return commentNoticeLIZLLL.getLabelTracking();
        }
        if (LJIIIIZZ(baseNotice) && baseNotice != null && baseNotice.interactiveGeneralNoticeStruct != null) {
            return "";
        }
        return null;
    }

    @JvmStatic
    public static final Comment LJI(BaseNotice baseNotice) {
        AdditionalComment additionalCommentLIZ;
        CommentNotice commentNoticeLIZLLL = LIZLLL(baseNotice);
        if (commentNoticeLIZLLL != null) {
            return commentNoticeLIZLLL.getLevel1Comment();
        }
        if (baseNotice != null && (additionalCommentLIZ = LIZ(baseNotice)) != null) {
            return additionalCommentLIZ.getLevel1Comment();
        }
        return null;
    }

    @JvmStatic
    public static final int LJII(BaseNotice baseNotice) {
        C2242301Cin c2242301Cin;
        CommentNotice commentNoticeLIZLLL = LIZLLL(baseNotice);
        if (commentNoticeLIZLLL != null) {
            return commentNoticeLIZLLL.getCommentType();
        }
        if (LJIIIIZZ(baseNotice)) {
            if (baseNotice != null && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null) {
                return c2242301Cin.LJJIIZ();
            }
            return 0;
        }
        return -1;
    }

    @JvmStatic
    public static final boolean LJIIIZ(BaseNotice baseNotice) {
        C2242301Cin c2242301Cin;
        if (baseNotice != null && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && LJIIIIZZ(baseNotice)) {
            if (c2242301Cin.LJJIIZ() == 29 || c2242301Cin.LJJIIZ() == 30) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIJ(BaseNotice baseNotice) {
        AdditionalComment additionalCommentLIZ;
        CommentNotice commentNoticeLIZLLL = LIZLLL(baseNotice);
        if (commentNoticeLIZLLL != null) {
            if (commentNoticeLIZLLL.getReplyComment() != null) {
                return true;
            }
            return false;
        }
        if (baseNotice != null && (additionalCommentLIZ = LIZ(baseNotice)) != null && additionalCommentLIZ.isReply()) {
            return true;
        }
        return false;
    }
}
