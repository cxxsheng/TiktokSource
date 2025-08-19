package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707620uQf {
    public final Message LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1707620uQf)) {
            return false;
        }
        C1707620uQf c1707620uQf = (C1707620uQf) obj;
        return Intrinsics.areEqual(this.LIZ, c1707620uQf.LIZ) && this.LIZIZ == c1707620uQf.LIZIZ && this.LIZJ == c1707620uQf.LIZJ;
    }

    public final int hashCode() {
        Message message = this.LIZ;
        int iHashCode = message == null ? 0 : message.hashCode();
        long j = this.LIZIZ;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReceiveSSETextEvent(message=");
        sb.append(this.LIZ);
        sb.append(", receiveTime=");
        sb.append(this.LIZIZ);
        sb.append(", index=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1707620uQf(Message message, int i, long j) {
        this.LIZ = message;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
