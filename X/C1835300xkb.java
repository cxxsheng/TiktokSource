package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0xkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835300xkb {
    @JvmStatic
    public static final String LIZ(Conversation conversation) {
        if (conversation == null) {
            return "unknown";
        }
        if (!conversation.isMute()) {
            return "all";
        }
        if (ConversationExtKt.LLILLJJLI(conversation)) {
            return "essential";
        }
        return "reject";
    }
}
