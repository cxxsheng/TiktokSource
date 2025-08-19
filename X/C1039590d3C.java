package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.AIProfileInfo;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0d3C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039590d3C {
    public static final boolean LIZ(Comment comment) {
        if (comment == null || comment.getAiCloneComment() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        if (commentRoot == null || (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) == null || awemeLIZIZ.aiCloneSwitch != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(Comment comment) {
        AIProfileInfo aiProfileInfo;
        String formatId;
        if (comment != null) {
            try {
                User user = comment.getUser();
                if (user != null && (aiProfileInfo = user.getAiProfileInfo()) != null && (formatId = aiProfileInfo.getFormatId()) != null) {
                    if (Long.parseLong(formatId) != 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.man.com305", "isaiforval", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static final void LIZLLL(CommentRoot<?> commentRoot, boolean z) {
        String aid;
        Aweme awemeLIZIZ;
        Aweme awemeLIZIZ2;
        if (commentRoot != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot)) != null) {
            awemeLIZIZ2.aiCloneSwitch = z ? 1 : 0;
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid);
        if (awemeById != null) {
            awemeById.aiCloneSwitch = z ? 1 : 0;
        }
    }
}
