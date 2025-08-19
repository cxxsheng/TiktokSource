package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515850K4u {
    public static final /* synthetic */ int LIZ = 0;

    public static Message LIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        boolean z = true;
        if (conversation.isLastHintMessageUpdated()) {
            Message lastHintMessage = conversation.getLastHintMessage();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DefaultHint ");
            sb.append(conversation.getConversationId());
            sb.append(" ## use lastHintMessage, is null: ");
            if (lastHintMessage != null) {
                z = false;
            }
            sb.append(z);
            IMLog.i(StringBuilderCache.release(sb));
            return lastHintMessage;
        }
        Message lastMessage = conversation.getLastMessage();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DefaultHint ");
        sb2.append(conversation.getConversationId());
        sb2.append(" ## use lastMessage, is null: ");
        if (lastMessage != null) {
            z = false;
        }
        sb2.append(z);
        IMLog.i(StringBuilderCache.release(sb2));
        return lastMessage;
    }
}
