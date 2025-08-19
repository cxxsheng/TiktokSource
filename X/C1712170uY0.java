package X;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uY0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712170uY0 {
    public static final String LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        int conversationType = message.getConversationType();
        if (conversationType == IMEnum.ConversationType.GROUP_CHAT) {
            return "group";
        }
        if (conversationType == IMEnum.ConversationType.CONSULT_CHAT) {
            return "consult";
        }
        if (conversationType == IMEnum.ConversationType.THREAD_CHAT) {
            return "thread";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (ConversationExtKt.LLJILJIL(conversationLJII, true)) {
            return "ai_private";
        }
        if (ConversationExtKt.LLJJIJIL(conversationLJII)) {
            return "ai_role";
        }
        return "private";
    }
}
