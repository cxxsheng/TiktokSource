package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575790MbO {
    public final Message LIZ;
    public final Integer LIZIZ;
    public final Message LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C575790MbO)) {
            return false;
        }
        C575790MbO c575790MbO = (C575790MbO) obj;
        return Intrinsics.areEqual(this.LIZ, c575790MbO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c575790MbO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c575790MbO.LIZJ);
    }

    public final int hashCode() {
        Message message = this.LIZ;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Message message2 = this.LIZJ;
        return iHashCode2 + (message2 != null ? message2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SayHelloMessage(message=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", prevMessage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C575790MbO() {
        this(null, 0, null);
    }

    public C575790MbO(Message message, Integer num, Message message2) {
        this.LIZ = message;
        this.LIZIZ = num;
        this.LIZJ = message2;
    }
}
