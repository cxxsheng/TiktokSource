package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uVK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710510uVK {
    public final Conversation LIZ;
    public final UpdateConversationInfo LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1710510uVK)) {
            return false;
        }
        C1710510uVK c1710510uVK = (C1710510uVK) obj;
        return Intrinsics.areEqual(this.LIZ, c1710510uVK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1710510uVK.LIZIZ);
    }

    public final int hashCode() {
        Conversation conversation = this.LIZ;
        int iHashCode = (conversation == null ? 0 : conversation.hashCode()) * 31;
        UpdateConversationInfo updateConversationInfo = this.LIZIZ;
        return iHashCode + (updateConversationInfo != null ? updateConversationInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationUpdate(conversation=");
        sb.append(this.LIZ);
        sb.append(", info=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1710510uVK(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        this.LIZ = conversation;
        this.LIZIZ = updateConversationInfo;
    }
}
