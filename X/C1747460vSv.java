package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747460vSv {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        SessionInfo.Companion companion = SessionInfo.Companion;
        String conversationId = conversation.getConversationId();
        if (conversationId == null) {
            conversationId = "";
        }
        companion.getClass();
        int iLIZIZ = SessionInfo.Companion.LIZIZ(conversationId);
        if (iLIZIZ != 0) {
            if (iLIZIZ != 1) {
                return "";
            }
            return "chat_half";
        }
        return "chat";
    }

    public static boolean LIZIZ(Conversation conversation, C15NB data) {
        InterfaceC1747490vSy interfaceC1747490vSy;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!C1755000vf5.LIZ(conversation)) {
            IMLog2.LJIIJ(IMModuleTag.STREAK, "zyh ttt continue_chat_isOpen close", null);
            return true;
        }
        if (conversation.isGroupChat()) {
            interfaceC1747490vSy = C1747470vSw.LIZ;
        } else {
            interfaceC1747490vSy = C1747480vSx.LIZ;
        }
        return interfaceC1747490vSy.LIZ(conversation, data, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(android.content.Context r8, com.bytedance.im.core.model.Conversation r9, com.bytedance.im.core.model.Message r10, java.lang.String r11, java.util.Map r12, java.lang.String r13, int r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1747460vSv.LIZJ(android.content.Context, com.bytedance.im.core.model.Conversation, com.bytedance.im.core.model.Message, java.lang.String, java.util.Map, java.lang.String, int):void");
    }
}
