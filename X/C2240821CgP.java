package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.VoteNotice;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1CgP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240821CgP {
    public static final /* synthetic */ int LIZ = 0;

    public static C14GB LIZ(BaseNotice baseNotice) {
        if (baseNotice == null) {
            return null;
        }
        if (baseNotice.getCommentNotice() != null) {
            return baseNotice.getCommentNotice();
        }
        if (baseNotice.getAtMe() != null) {
            return baseNotice.getAtMe();
        }
        if (baseNotice.getVoteNotice() != null) {
            return baseNotice.getVoteNotice();
        }
        if (baseNotice.getDiggNotice() != null) {
            return baseNotice.getDiggNotice();
        }
        if (baseNotice.getForwardNotice() != null) {
            return baseNotice.getForwardNotice();
        }
        if (C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false) && baseNotice.getVisitorNoticeStruct() != null) {
            return baseNotice.getVisitorNoticeStruct();
        }
        C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
        if (c2242301Cin == null) {
            return null;
        }
        return c2242301Cin;
    }

    @JvmStatic
    public static final User LIZIZ(BaseNotice baseNotice) {
        C2242301Cin c2242301Cin;
        FollowNotice followNotice;
        C2240861CgT visitorNoticeStruct;
        List<User> listLIZLLL;
        List<User> listLIZLLL2;
        C2240871CgU forwardNotice;
        DiggNotice diggNotice;
        List<User> users;
        VoteNotice voteNotice;
        List<User> listLJI;
        AtMe atMe;
        CommentNotice commentNotice;
        CommentNotice commentNotice2;
        Comment comment;
        Comment comment2;
        if (baseNotice == null) {
            return null;
        }
        if (baseNotice.getCommentNotice() != null && (commentNotice = baseNotice.getCommentNotice()) != null && commentNotice.getComment() != null && (commentNotice2 = baseNotice.getCommentNotice()) != null && (comment = commentNotice2.getComment()) != null && comment.getUser() != null) {
            CommentNotice commentNotice3 = baseNotice.getCommentNotice();
            if (commentNotice3 == null || (comment2 = commentNotice3.getComment()) == null) {
                return null;
            }
            return comment2.getUser();
        }
        if (baseNotice.getAtMe() != null && (atMe = baseNotice.getAtMe()) != null && atMe.getUser() != null) {
            AtMe atMe2 = baseNotice.getAtMe();
            if (atMe2 == null) {
                return null;
            }
            return atMe2.getUser();
        }
        if (baseNotice.getVoteNotice() != null && (voteNotice = baseNotice.getVoteNotice()) != null && voteNotice.LJI() != null) {
            VoteNotice voteNotice2 = baseNotice.getVoteNotice();
            if (voteNotice2 == null || (listLJI = voteNotice2.LJI()) == null) {
                return null;
            }
            return listLJI.get(0);
        }
        if (baseNotice.getDiggNotice() != null && (diggNotice = baseNotice.getDiggNotice()) != null && diggNotice.getUser() != null) {
            DiggNotice diggNotice2 = baseNotice.getDiggNotice();
            if (diggNotice2 == null || (users = diggNotice2.getUsers()) == null) {
                return null;
            }
            return users.get(0);
        }
        if (baseNotice.getForwardNotice() != null && (forwardNotice = baseNotice.getForwardNotice()) != null && forwardNotice.getUser() != null) {
            C2240871CgU forwardNotice2 = baseNotice.getForwardNotice();
            if (forwardNotice2 == null) {
                return null;
            }
            return forwardNotice2.getUser();
        }
        if (C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false) && (visitorNoticeStruct = baseNotice.getVisitorNoticeStruct()) != null && (listLIZLLL = visitorNoticeStruct.LIZLLL()) != null && (!listLIZLLL.isEmpty())) {
            C2240861CgT visitorNoticeStruct2 = baseNotice.getVisitorNoticeStruct();
            if (visitorNoticeStruct2 == null || (listLIZLLL2 = visitorNoticeStruct2.LIZLLL()) == null) {
                return null;
            }
            return listLIZLLL2.get(0);
        }
        if (baseNotice.getFollowNotice() != null && (followNotice = baseNotice.getFollowNotice()) != null && followNotice.getUser() != null) {
            FollowNotice followNotice2 = baseNotice.getFollowNotice();
            if (followNotice2 == null) {
                return null;
            }
            return followNotice2.getUser();
        }
        C2242301Cin c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct;
        if (c2242301Cin2 == null || c2242301Cin2.getUser() == null || (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) == null) {
            return null;
        }
        return c2242301Cin.getUser();
    }
}
