package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;

/* renamed from: X.0LXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548840LXr {
    public static final C548850LXs LIZ(Conversation conversation) {
        String strLIZIZ = null;
        if (conversation == null) {
            return null;
        }
        ChatTheme chatThemeLIZ = C548820LXp.LIZ(C0LYA.a, conversation);
        String conversationId = conversation.getConversationId();
        if (chatThemeLIZ == null) {
            return null;
        }
        String type = chatThemeLIZ.getType();
        C548790LXm c548790LXm = C548790LXm.LIZ;
        if (conversationId == null) {
            conversationId = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        c548790LXm.getClass();
        C548800LXn c548800LXnLIZ = C548790LXm.LIZ(conversationId);
        if (c548800LXnLIZ != null) {
            strLIZIZ = c548800LXnLIZ.LIZIZ();
        }
        return new C548850LXs(type, strLIZIZ, chatThemeLIZ.getThemeVersion(), chatThemeLIZ.getUsingBubble().getId());
    }
}
