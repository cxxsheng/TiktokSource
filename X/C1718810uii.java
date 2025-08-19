package X;

import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.Lazy;

/* renamed from: X.0uii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718810uii {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(SessionInfo sessionInfo) {
        String conversationId;
        IMUser singleChatFromUser;
        String str = C1745440vPf.LIZ;
        Lazy lazy = ImStoryChangeShowExperiment.LIZ;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        if (!ImStoryChangeShowExperiment.LIZ(conversationId, 2) || sessionInfo == null || sessionInfo.isEnterpriseChat() || sessionInfo.isThreadChat()) {
            return false;
        }
        if (((!sessionInfo.isSingleChat() || (singleChatFromUser = sessionInfo.getSingleChatFromUser()) == null || singleChatFromUser.getFollowStatus() != 2) && !sessionInfo.isGroupChat()) || C0FQE.LIZIZ().isUserEnterprise()) {
            return false;
        }
        return true;
    }
}
