package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lrf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560400Lrf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SessionInfo sessionInfo) {
        String str;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        map.put("conversation_id", sessionInfo.getConversationId());
        String singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
        if (singleChatFromUserId != null) {
            map.put("user_id", singleChatFromUserId);
        }
        if (ConversationExtKt.LLJJJ(sessionInfo)) {
            str = "ai_role";
        } else if (sessionInfo.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        map.put("chat_type", str);
        map.put("to_status", "audio");
        C1866710yZG.LJFF("click_chat_audio_icon", map);
    }
}
