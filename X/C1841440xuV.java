package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* renamed from: X.0xuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841440xuV implements C0H1X<Conversation> {
    public static final C1841440xuV a = new C1841440xuV();

    public static int LIZ(Conversation conversation) {
        if (conversation == null || !conversation.isStickTop()) {
            return 0;
        }
        return 50;
    }

    public static long LIZIZ(Conversation conversation) {
        long createdAt = 0;
        if (conversation == null) {
            return 0L;
        }
        Message lastMessage = conversation.getLastMessage();
        if (lastMessage != null) {
            createdAt = lastMessage.getCreatedAt();
        }
        if (conversation.isStickTop()) {
            return Math.max(createdAt, conversation.getUpdatedTime());
        }
        return createdAt;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long lValueOf;
        Conversation conversation = (Conversation) obj;
        Conversation conversation2 = (Conversation) obj2;
        int iLIZ = LIZ(conversation);
        int iLIZ2 = LIZ(conversation2);
        if (iLIZ == iLIZ2) {
            if (conversation2 != null) {
                lValueOf = Long.valueOf(LIZIZ(conversation2));
            } else {
                lValueOf = null;
            }
            return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(LIZIZ(conversation)));
        }
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(iLIZ2), Integer.valueOf(iLIZ));
    }
}
