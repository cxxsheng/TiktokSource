package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504740Jk5 {
    public final Message LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504740Jk5)) {
            return false;
        }
        C504740Jk5 c504740Jk5 = (C504740Jk5) obj;
        return Intrinsics.areEqual(this.LIZ, c504740Jk5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c504740Jk5.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgExtEvent(message=");
        sb.append(this.LIZ);
        sb.append(", resName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C504740Jk5(Message message, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = str;
    }
}
