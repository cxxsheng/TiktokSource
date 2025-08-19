package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;

/* renamed from: X.0uIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1702850uIy {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Conversation conversation, Message message, SessionInfo sessionInfo) {
        Integer numValueOf;
        if (sessionInfo != null) {
            numValueOf = Integer.valueOf(sessionInfo.getChatType());
        } else {
            numValueOf = null;
        }
        if (ConversationExtKt.LLJZ(conversation, numValueOf) && MessageExtKt.LIZJ(message)) {
            if (sessionInfo != null) {
                if (!sessionInfo.isShareMerge() && !sessionInfo.isThreadChat() && sessionInfo.getSelectMsgType() != 1 && !sessionInfo.isThreadRoot()) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }
}
