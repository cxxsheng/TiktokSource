package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733130v5o {
    public final Message LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopMessageModelWrapper(topMessage=");
        sb.append(this.LIZ);
        sb.append(", topTime=");
        sb.append(this.LIZIZ);
        sb.append(", hasClicked=");
        sb.append(this.LIZJ);
        sb.append(", hasMobbed=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        Message message = this.LIZ;
        if (message != null) {
            iHashCode = message.hashCode();
        } else {
            iHashCode = 0;
        }
        long j = this.LIZIZ;
        int i2 = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        int i3 = 1231;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i4 = (i2 + i) * 31;
        if (!this.LIZLLL) {
            i3 = 1237;
        }
        return i4 + i3;
    }

    public final boolean equals(Object obj) {
        Message message;
        if (!(obj instanceof C1733130v5o) || (message = this.LIZ) == null) {
            return false;
        }
        C1733130v5o c1733130v5o = (C1733130v5o) obj;
        if (c1733130v5o.LIZ == null || message.getMsgId() != c1733130v5o.LIZ.getMsgId() || this.LIZIZ != c1733130v5o.LIZIZ) {
            return false;
        }
        return true;
    }

    public C1733130v5o(Message topMessage, long j, boolean z) {
        Intrinsics.checkNotNullParameter(topMessage, "topMessage");
        this.LIZ = topMessage;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = false;
    }
}
