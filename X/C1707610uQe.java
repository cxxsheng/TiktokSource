package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707610uQe {
    public final Message LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1707610uQe)) {
            return false;
        }
        C1707610uQe c1707610uQe = (C1707610uQe) obj;
        return Intrinsics.areEqual(this.LIZ, c1707610uQe.LIZ) && this.LIZIZ == c1707610uQe.LIZIZ && this.LIZJ == c1707610uQe.LIZJ;
    }

    public final int hashCode() {
        Message message = this.LIZ;
        int iHashCode = message == null ? 0 : message.hashCode();
        long j = this.LIZIZ;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReceiveSSEAudioEvent(message=");
        sb.append(this.LIZ);
        sb.append(", interval=");
        sb.append(this.LIZIZ);
        sb.append(", index=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1707610uQe(Message message, int i, long j) {
        this.LIZ = message;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
