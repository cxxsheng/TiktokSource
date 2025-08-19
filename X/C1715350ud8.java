package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ud8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715350ud8 {
    public final Message LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1715350ud8)) {
            return false;
        }
        C1715350ud8 c1715350ud8 = (C1715350ud8) obj;
        return Intrinsics.areEqual(this.LIZ, c1715350ud8.LIZ) && this.LIZIZ == c1715350ud8.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1715350ud8.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgChangeEvent(message=");
        sb.append(this.LIZ);
        sb.append(", changeEvent=");
        sb.append(this.LIZIZ);
        sb.append(", reason=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1715350ud8(int i, Message message, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
