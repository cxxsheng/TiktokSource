package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578630r4c {
    public final boolean LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final C1578720r4l LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1578630r4c)) {
            return false;
        }
        C1578630r4c c1578630r4c = (C1578630r4c) obj;
        return this.LIZ == c1578630r4c.LIZ && this.LIZIZ == c1578630r4c.LIZIZ && this.LIZJ == c1578630r4c.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1578630r4c.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((((i * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C1578720r4l c1578720r4l = this.LIZLLL;
        return i2 + (c1578720r4l == null ? 0 : c1578720r4l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateChannelConfig(autoInvite=");
        sb.append(this.LIZ);
        sb.append(", inviteDelay=");
        sb.append(this.LIZIZ);
        sb.append(", toast=");
        sb.append(this.LIZJ);
        sb.append(", logInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1578630r4c(boolean z, long j, boolean z2, C1578720r4l c1578720r4l) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = z2;
        this.LIZLLL = c1578720r4l;
    }
}
