package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0LeY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552270LeY {
    public boolean LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public C552270LeY() {
        this(false, 0, 0L, false, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C552270LeY)) {
            return false;
        }
        C552270LeY c552270LeY = (C552270LeY) obj;
        return this.LIZ == c552270LeY.LIZ && this.LIZIZ == c552270LeY.LIZIZ && this.LIZJ == c552270LeY.LIZJ && this.LIZLLL == c552270LeY.LIZLLL;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        return ((i + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FastRefreshConfig(enableUseUnread=");
        sb.append(this.LIZ);
        sb.append(", minUnreadCount=");
        sb.append(this.LIZIZ);
        sb.append(", delayTimeInMillis=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C552270LeY(boolean z, int i, long j, boolean z2, int i2) {
        z = (i2 & 1) != 0 ? false : z;
        i = (i2 & 2) != 0 ? 2 : i;
        j = (i2 & 4) != 0 ? 200L : j;
        z2 = (i2 & 8) != 0 ? false : z2;
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = z2;
    }
}
