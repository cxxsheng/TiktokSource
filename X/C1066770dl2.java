package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;

/* renamed from: X.0dl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066770dl2 {
    public static boolean LIZJ(Aweme aweme, User user) {
        if (aweme != null && aweme.getAuthor() != null && aweme.getAuthor().getUid() != null && user != null && user.getUid() != null && user.getUid().equals(aweme.getAuthor().getUid())) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(FragmentActivity fragmentActivity, BaseNotice baseNotice, User user, boolean z) {
        Comment commentLIZJ = C2242311Cio.LIZJ(baseNotice);
        Aweme awemeLIZIZ = C2242311Cio.LIZIZ(baseNotice);
        if (awemeLIZIZ != null && !awemeLIZIZ.isDelete()) {
            if (commentLIZJ != null && commentLIZJ.getStatus() != 0 && commentLIZJ.getUser() != null) {
                if (PrivacyPermissionService.LIZIZ.LIZ(awemeLIZIZ) && !LIZJ(awemeLIZIZ, user)) {
                    DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f114665).show();
                    return true;
                }
                User user2 = commentLIZJ.getUser();
                if (user2 == null || (!LIZJ(awemeLIZIZ, user) && (user2.isBlock() || user2.isBlocked()))) {
                    DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f1163ae).show();
                    return true;
                }
                if (!z) {
                    return false;
                }
                DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f114ca8).show();
                return true;
            }
            DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f1163ae).show();
            return true;
        }
        DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f1163f6).show();
        return true;
    }

    public static boolean LIZ(FragmentActivity fragmentActivity, BaseNotice baseNotice, User user, boolean z, boolean z2, boolean z3) {
        boolean z4;
        User user2;
        Aweme awemeLIZIZ = C2242311Cio.LIZIZ(baseNotice);
        Comment commentLIZJ = C2242311Cio.LIZJ(baseNotice);
        if (awemeLIZIZ != null && !awemeLIZIZ.isDelete()) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z4) {
            DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f1163f6).show();
            return true;
        }
        if (awemeLIZIZ != null && awemeLIZIZ.getAuthor() != null && user != null && user.getUid() != null && !user.getUid().equals(awemeLIZIZ.getAuthor().getUid()) && PrivacyPermissionService.LIZIZ.LIZ(awemeLIZIZ)) {
            DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f1163f6).show();
            return true;
        }
        if (commentLIZJ == null || commentLIZJ.getStatus() == 0 || commentLIZJ.getStatus() == 2 || (user2 = commentLIZJ.getUser()) == null || awemeLIZIZ == null || (!LIZJ(awemeLIZIZ, user) && (user2.isBlock() || user2.isBlocked()))) {
            DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f1163ae).show();
            return true;
        }
        if (z) {
            DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f114ca8).show();
            return true;
        }
        if (awemeLIZIZ != null && awemeLIZIZ.getAuthor() != null && awemeLIZIZ.getAuthorUid() != null && !awemeLIZIZ.getAuthorUid().equals(AccountProxyService.userService().getCurUserId()) && awemeLIZIZ.getAuthor().getFollowStatus() != 2 && awemeLIZIZ.getStatus() != null && PrivacyPermissionService.LIZIZ.LJIIJJI(awemeLIZIZ)) {
            if (z2) {
                DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f1163e8).show();
            } else if (z3) {
                DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f1163e9).show();
                return true;
            }
            return true;
        }
        Comment commentLJI = C2242311Cio.LJI(baseNotice);
        if (commentLJI == null || (commentLJI.getStatus() != 0 && commentLJI.getStatus() != 2)) {
            return false;
        }
        DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f1163da).show();
        return true;
    }
}
