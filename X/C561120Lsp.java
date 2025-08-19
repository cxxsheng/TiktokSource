package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561120Lsp {
    public static final InterfaceC559030LpS LIZIZ(InterfaceC559030LpS interfaceC559030LpS, String str) {
        Intrinsics.checkNotNullParameter(interfaceC559030LpS, "<this>");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return interfaceC559030LpS;
        }
        interfaceC559030LpS.LJIL(conversationLJII.getMemberCount(), "member_count");
        return interfaceC559030LpS;
    }

    public static final void LIZ(InterfaceC559030LpS interfaceC559030LpS, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(interfaceC559030LpS, "<this>");
        interfaceC559030LpS.LJJIFFI("conversation_id", str);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            return;
        }
        if (conversationLJII.isGroupChat()) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        interfaceC559030LpS.LJJIFFI("chat_type", str2);
        if (conversationLJII.isSingleChat()) {
            return;
        }
        interfaceC559030LpS.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversationLJII));
        interfaceC559030LpS.LJJIFFI("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
        interfaceC559030LpS.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
    }
}
