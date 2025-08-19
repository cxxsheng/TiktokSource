package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;

/* renamed from: X.0v70, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733870v70 {
    public static RtcChatCallHelper.CallingCheckParams LIZ(SessionInfo sessionInfo) {
        IMUser fromUser = null;
        if (sessionInfo == null) {
            return null;
        }
        int chatType = sessionInfo.getChatType();
        String conversationId = sessionInfo.getConversationId();
        boolean loadingByHalfScreen = sessionInfo.getLoadingByHalfScreen();
        boolean zIsSingleChat = sessionInfo.isSingleChat();
        if (sessionInfo instanceof SingleSessionInfo) {
            fromUser = ((SingleSessionInfo) sessionInfo).getFromUser();
        }
        return new RtcChatCallHelper.CallingCheckParams(chatType, conversationId, loadingByHalfScreen, zIsSingleChat, fromUser, true);
    }
}
