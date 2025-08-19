package X;

import com.bytedance.im.core.model.Conversation;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.streak.pet.util.ChatRoomStreakDataCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vTN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747740vTN {
    public static final String LIZIZ(Conversation conversation) {
        if (conversation == null) {
            return null;
        }
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C15NB c15nbLIZIZ = ChatRoomStreakDataCache.LIZIZ(conversationId);
        if (c15nbLIZIZ == null) {
            return null;
        }
        return C1747730vTM.LJ(c15nbLIZIZ);
    }

    public static final C1747810vTU LIZJ(Conversation conversation) {
        C1747820vTV c1747820vTV;
        if (conversation == null) {
            return null;
        }
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C15NB c15nbLIZIZ = ChatRoomStreakDataCache.LIZIZ(conversationId);
        if (c15nbLIZIZ == null || (c1747820vTV = c15nbLIZIZ.i) == null) {
            return null;
        }
        return c1747820vTV.LIZ;
    }

    public static final List<String> LIZ(Conversation conversation) {
        C1747820vTV c1747820vTV;
        String str;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C15NB c15nbLIZIZ = ChatRoomStreakDataCache.LIZIZ(conversationId);
        if (c15nbLIZIZ != null && (c1747820vTV = c15nbLIZIZ.i) != null && (str = c1747820vTV.LIZIZ) != null) {
            return (List) GsonUtil.LJIIIIZZ(str, new TypeToken<List<String>>() { // from class: X.08Aj
            }.getType());
        }
        return null;
    }

    public static boolean LIZLLL(Conversation conversation, int i) {
        boolean z;
        boolean z2 = false;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if (conversation == null) {
            return true;
        }
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C15NB c15nbLIZIZ = ChatRoomStreakDataCache.LIZIZ(conversationId);
        if (c15nbLIZIZ == null) {
            return true;
        }
        return C1747730vTM.LJIIIIZZ(conversation, c15nbLIZIZ, z, z2);
    }
}
