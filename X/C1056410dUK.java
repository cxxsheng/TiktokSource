package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dUK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056410dUK {
    public final long LIZ;
    public long LIZIZ;
    public final C1056420dUL LIZJ;

    public C1056410dUK() {
        this(0L, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1056410dUK)) {
            return false;
        }
        C1056410dUK c1056410dUK = (C1056410dUK) obj;
        return this.LIZ == c1056410dUK.LIZ && this.LIZIZ == c1056410dUK.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1056410dUK.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        C1056420dUL c1056420dUL = this.LIZJ;
        return i2 + (c1056420dUL == null ? 0 : c1056420dUL.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeRecorder(startAt=");
        sb.append(this.LIZ);
        sb.append(", endAt=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1056410dUK(long j, C1056420dUL c1056420dUL, int i) {
        j = (i & 1) != 0 ? 0L : j;
        c1056420dUL = (i & 4) != 0 ? null : c1056420dUL;
        this.LIZ = j;
        this.LIZIZ = 0L;
        this.LIZJ = c1056420dUL;
    }
}
