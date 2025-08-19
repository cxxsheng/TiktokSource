package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503580JiD {
    public final Message LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C503580JiD) && Intrinsics.areEqual(this.LIZ, ((C503580JiD) obj).LIZ);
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
        sb.append("SendMessageEvent(message=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C503580JiD(Message message) {
        this.LIZ = message;
    }
}
