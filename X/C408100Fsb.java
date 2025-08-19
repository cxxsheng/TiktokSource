package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408100Fsb {
    public final long LIZ;
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408100Fsb)) {
            return false;
        }
        C408100Fsb c408100Fsb = (C408100Fsb) obj;
        return this.LIZ == c408100Fsb.LIZ && Intrinsics.areEqual(this.LIZIZ, c408100Fsb.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Long l = this.LIZIZ;
        return i + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchChannelInfoVersion(version=");
        sb.append(this.LIZ);
        sb.append(", messageId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408100Fsb(long j, Long l) {
        this.LIZ = j;
        this.LIZIZ = l;
    }
}
