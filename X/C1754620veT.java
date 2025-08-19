package X;

import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0veT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754620veT {
    @JvmStatic
    public static ConversationModelImpl LIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1730040v0p.LIZ.getClass();
        return new ConversationModelImpl(conversationId);
    }

    @JvmStatic
    public static String LIZJ(String str) {
        String strLIZ = ((C1754660veX) C1730040v0p.LIZ).LIZ(str);
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @JvmStatic
    public static long LJ(String str) {
        C1730040v0p.LIZ.getClass();
        return C20433614qh.LJFF().getUidFromConversationId(str);
    }

    @JvmStatic
    public static String LIZIZ(long j) {
        String strLIZ = ((C1754660veX) C1730040v0p.LIZ).LIZ(String.valueOf(j));
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @JvmStatic
    public static long LIZLLL(long j) {
        Conversation conversation = C20433614qh.LJ().getConversation(((C1754660veX) C1730040v0p.LIZ).LIZ(String.valueOf(j)));
        if (conversation != null) {
            return conversation.getConversationShortId();
        }
        return 0L;
    }
}
