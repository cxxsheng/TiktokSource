package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715390udC {
    public final Message LIZ;
    public final String LIZIZ;

    public C1715390udC() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1715390udC)) {
            return false;
        }
        C1715390udC c1715390udC = (C1715390udC) obj;
        return Intrinsics.areEqual(this.LIZ, c1715390udC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1715390udC.LIZIZ);
    }

    public final int hashCode() {
        Message message = this.LIZ;
        return ((message == null ? 0 : message.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateMessageEvent(message=");
        sb.append(this.LIZ);
        sb.append(", updateInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1715390udC(int i) {
        this(null, "");
    }

    public C1715390udC(Message message, String updateInfo) {
        Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
        this.LIZ = message;
        this.LIZIZ = updateInfo;
    }
}
