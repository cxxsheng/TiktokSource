package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504970JkS {
    public final Conversation LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C504970JkS) && Intrinsics.areEqual(this.LIZ, ((C504970JkS) obj).LIZ);
    }

    public final int hashCode() {
        Conversation conversation = this.LIZ;
        if (conversation == null) {
            return 0;
        }
        return conversation.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshTopMessageEvent(conversation=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C504970JkS(Conversation conversation) {
        this.LIZ = conversation;
    }
}
