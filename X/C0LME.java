package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoComment;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoCommentExtKt;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0LME, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LME {
    public static final void LIZ(Activity activity, Aweme aweme, String str, C1072730due c1072730due) {
        String aid;
        User author;
        C1058930dYO c1058930dYOLIZ = c1072730due.LJI.LIZ();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        BravoCommentExtKt.LIZ(BravoComment.Companion.get().createCommentController(), activity, new BravoConfig("0", aid, str, author, aweme, c1058930dYOLIZ.LIZ, null, 64), c1072730due.LIZIZ(), c1058930dYOLIZ);
    }
}
