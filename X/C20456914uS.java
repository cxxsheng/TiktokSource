package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20456914uS {
    public final int LIZ;
    public final Message LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20456914uS)) {
            return false;
        }
        C20456914uS c20456914uS = (C20456914uS) obj;
        return this.LIZ == c20456914uS.LIZ && Intrinsics.areEqual(this.LIZIZ, c20456914uS.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Message message = this.LIZIZ;
        return i + (message == null ? 0 : message.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationParams(scene=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20456914uS() {
        this(-1, null);
    }

    public C20456914uS(int i, Message message) {
        this.LIZ = i;
        this.LIZIZ = message;
    }
}
