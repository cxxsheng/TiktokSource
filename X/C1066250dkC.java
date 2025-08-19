package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.comment.ab.AdCommentClueConfig;
import com.ss.android.ugc.aweme.comment.model.AdComponent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066250dkC {
    public static final void LIZIZ(Comment comment) {
        String replyToUserId;
        String uid;
        List<Comment> replyComments = comment.getReplyComments();
        if (replyComments != null) {
            for (Comment comment2 : replyComments) {
                if (comment2.getAdComponent() != null && ((replyToUserId = comment2.getReplyToUserId()) == null || replyToUserId.length() == 0)) {
                    User user = comment.getUser();
                    if (user != null) {
                        uid = user.getUid();
                    } else {
                        uid = null;
                    }
                    comment2.setReplyToUserId(uid);
                }
            }
        }
    }

    public static final String LIZ(Comment comment) {
        AdComponent adComponent;
        C1066260dkD c1066260dkD;
        if (comment == null) {
            return null;
        }
        LIZIZ(comment);
        String curUserId = AccountProxyService.userService().getCurUserId();
        if ((curUserId != null && !Intrinsics.areEqual(curUserId, comment.getReplyToUserId())) || (adComponent = comment.getAdComponent()) == null) {
            return null;
        }
        int type = adComponent.getType();
        String adPageId = adComponent.getAdPageId();
        if (type != 1 || adPageId == null || adPageId.length() == 0 || (c1066260dkD = (C1066260dkD) AdCommentClueConfig.LIZ.getValue()) == null) {
            return null;
        }
        return c1066260dkD.LIZIZ();
    }
}
