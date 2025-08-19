package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MW7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MW7 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Message msg, boolean z, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(msg.getConversationId());
        if (!z && (sessionInfo instanceof GroupSessionInfo)) {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJJLIIIJJI((GroupSessionInfo) sessionInfo) && CommonExtKt.LJIILL(msg) && !C1729600v07.LJJJJI(msg) && !ConversationExtKt.LLILZ(conversationLJII)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
