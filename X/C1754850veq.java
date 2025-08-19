package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0veq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754850veq {
    public static String LIZ = "";

    public static void LIZ(int i, String cid, String enterMethod, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        if (conversationLJII == null) {
            return;
        }
        if (i == 14) {
            str = "folding_box";
        } else {
            str = "message";
        }
        C1859610yNo.LIZJ(new C1859620yNp("chat_delete_click", enterMethod, "group", conversationLJII.getConversationId(), "", str, ConversationExtKt.LJJJLZIJ(conversationLJII), false, true, z, null));
    }
}
