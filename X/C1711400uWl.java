package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711400uWl extends IMMobEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1711400uWl(SessionInfo sessionInfo, String type, String enterFrom, String entranceFrom) {
        String conversationId;
        String conversationId2;
        super("format_publish_preview_page", enterFrom, "live_format");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        LIZJ("format_entrance", entranceFrom);
        LIZJ("event_type", type);
        LIZJ("chat_id", C1854550yFe.LJJIIZ((sessionInfo == null || (conversationId2 = sessionInfo.getConversationId()) == null) ? "" : conversationId2));
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII != null && ConversationExtKt.LLJILJIL(conversationLJII, true)) {
            String str = conversationLJII.getLocalExt().get("format_id");
            LIZJ("format_id", str == null ? "" : str);
            String str2 = conversationLJII.getLocalExt().get("format_owner_id");
            LIZJ("format_owner_id", str2 == null ? "" : str2);
            String strLJIL = ConversationExtKt.LJIL(conversationLJII);
            LIZJ("format_digital_human_id", strLJIL != null ? strLJIL : "");
        }
    }
}
