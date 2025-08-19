package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741130SvU {
    public final long LIZ = SystemClock.elapsedRealtime();
    public volatile C741140SvV LIZIZ = null;
    public volatile C741140SvV LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C741130SvU)) {
            return false;
        }
        C741130SvU c741130SvU = (C741130SvU) obj;
        return this.LIZ == c741130SvU.LIZ && Intrinsics.areEqual(this.LIZIZ, c741130SvU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c741130SvU.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ == null ? 0 : this.LIZIZ.hashCode())) * 31) + (this.LIZJ != null ? this.LIZJ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CalcItem(timestamp=");
        sb.append(this.LIZ);
        sb.append(", targetPos=");
        sb.append(this.LIZIZ);
        sb.append(", realPos=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
