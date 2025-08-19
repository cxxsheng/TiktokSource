package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.streak.pet.util.ChatRoomStreakDataCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vTD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747640vTD {
    public static final String LIZ(Conversation conversation) {
        C1747820vTV c1747820vTV;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C15NB c15nbLIZIZ = ChatRoomStreakDataCache.LIZIZ(conversationId);
        if (c15nbLIZIZ != null && (c1747820vTV = c15nbLIZIZ.i) != null) {
            return c1747820vTV.LIZ();
        }
        return null;
    }
}
