package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0cvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035110cvy {
    public static boolean LIZ(CommentRoot commentRoot) {
        Aweme awemeLIZIZ;
        String extra;
        boolean z = false;
        if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && C19L1.LIZLLL(awemeLIZIZ)) {
            try {
                AnchorInfo anchorInfo = awemeLIZIZ.getAnchorInfo();
                if (anchorInfo == null || (extra = anchorInfo.getExtra()) == null) {
                    extra = "";
                }
                if (new JSONObject(new JSONObject(extra).optString("ent_comment_tab")).optInt("can_show") == 1) {
                    z = true;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return z;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ent3.EntertainmentCommentListPage$Companion", "canShowEntertainmentCommentTab$aweme_comment_release", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return z;
    }
}
