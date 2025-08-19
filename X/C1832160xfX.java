package X;

import com.bytedance.im.core.model.Conversation;

/* renamed from: X.0xfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832160xfX {
    public static void LIZ(Conversation conversation, String str) {
        String conversationId;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("action_type", str);
        C561100Lsn.LIZ(c1849320y7D, "group_scale_upgrade_popup");
    }
}
