package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CommentWordsRecommendStruct;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056040dTj {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Aweme aweme, Boolean bool) {
        List<String> list;
        CommentWordsRecommendStruct commentWordsRecommendStruct;
        String authorUid = null;
        if (aweme != null && (commentWordsRecommendStruct = aweme.commentWordsRecommend) != null) {
            list = commentWordsRecommendStruct.zeroComment;
        } else {
            list = null;
        }
        if (list == null || list.isEmpty() || !Intrinsics.areEqual(bool, Boolean.FALSE) || aweme == null || aweme.getAuthorUid() == null) {
            return false;
        }
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        if (Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId()) || !CommentControlUtil.LJ(C1050820dLJ.LIZ(aweme)) || !CommentControlUtil.LIZ(C1050820dLJ.LIZ(aweme)) || Intrinsics.areEqual(C807920Vfv.LIZ.LIZ("need_personal_recommend", ProfileManager.VERSION), "0")) {
            return false;
        }
        return true;
    }
}
