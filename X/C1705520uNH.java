package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.abtest.ABImAwemeReplyEmojiExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uNH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705520uNH {
    @JvmStatic
    public static AwemeReplyEmojiListViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (AwemeReplyEmojiListViewModel) C1727890uxM.LIZ(activity).get(AwemeReplyEmojiListViewModel.class);
    }

    @JvmStatic
    public static boolean LIZIZ(SessionInfo sessionInfo) {
        IMUser fromUser;
        if (sessionInfo == null || !ABImAwemeReplyEmojiExp.LIZJ()) {
            return false;
        }
        if (sessionInfo.getEnterFrom() == 2) {
            IMLog.i("disabled by FROM_STRANGER ");
        } else if (!(sessionInfo instanceof SingleSessionInfo) || ((fromUser = ((SingleSessionInfo) sessionInfo).getFromUser()) != null && fromUser.getFollowStatus() == 2)) {
            if (sessionInfo.isAuthorSupporterChat() && !C1709030uSw.LIZLLL()) {
                IMLog.i("disabled by author support");
                return false;
            }
            if (sessionInfo.isStrangerChat()) {
                IMLog.i("disabled by stranger chat");
                return false;
            }
            if (sessionInfo.isConsultChat()) {
                IMLog.i("disabled by consult chat");
                return false;
            }
            if (sessionInfo.isGroupChat()) {
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                if (!GroupConfigsManager.LJLLI(C1723450uqC.LIZ().LJII(sessionInfo.getConversationId()))) {
                    IMLog.i("disabled by group chat config");
                    return false;
                }
            }
            if (sessionInfo.isThreadChat()) {
                IMLog.i("disabled by thread root chat config");
                return false;
            }
            if (!sessionInfo.isShareMerge()) {
                return true;
            }
        } else {
            IMLog.i("disabled by not friend");
            return false;
        }
        return false;
    }
}
