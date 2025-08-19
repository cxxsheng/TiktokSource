package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;

/* renamed from: X.0xkE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835070xkE {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Conversation conversation) {
        if (ConversationExtKt.LLILL(conversation)) {
            return true;
        }
        int iLJJIIJZLJL = ConversationExtKt.LJJIIJZLJL(conversation);
        if (iLJJIIJZLJL != 1) {
            if (iLJJIIJZLJL != 2) {
                return true;
            }
            return ConversationExtKt.LLILL(conversation);
        }
        return ConversationExtKt.LLILLIZIL(conversation);
    }

    public static boolean LIZIZ(Conversation conversation) {
        if (ConversationExtKt.LLILL(conversation)) {
            return true;
        }
        if (ConversationExtKt.LJJIIZ(conversation) == 1) {
            return false;
        }
        int iLJJIIJZLJL = ConversationExtKt.LJJIIJZLJL(conversation);
        if (iLJJIIJZLJL != 1) {
            if (iLJJIIJZLJL != 2) {
                return true;
            }
            return ConversationExtKt.LLILL(conversation);
        }
        return ConversationExtKt.LLILLIZIL(conversation);
    }
}
