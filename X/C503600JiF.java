package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503600JiF {
    public final Message LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C503600JiF) && Intrinsics.areEqual(this.LIZ, ((C503600JiF) obj).LIZ);
    }

    public final int hashCode() {
        Message message = this.LIZ;
        if (message == null) {
            return 0;
        }
        return message.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteLocalMessageEvent(message=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C503600JiF(Message message) {
        this.LIZ = message;
    }
}
