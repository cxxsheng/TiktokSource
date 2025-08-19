package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;

/* renamed from: X.0xkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835080xkF {
    public static final boolean LIZ(Conversation conversation) {
        if (conversation == null) {
            return true;
        }
        if (ConversationExtKt.LLILZ(conversation)) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(ConversationExtKt.LJJIIJZLJL(conversation));
        if (numValueOf == null) {
            return true;
        }
        if (numValueOf.intValue() == 1) {
            return ConversationExtKt.LLILLIZIL(conversation);
        }
        if (numValueOf.intValue() != 2) {
            return true;
        }
        return ConversationExtKt.LLILL(conversation);
    }
}
