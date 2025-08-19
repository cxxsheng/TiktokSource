package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.147l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202558147l {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;

    public C202558147l() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C202558147l)) {
            return false;
        }
        C202558147l c202558147l = (C202558147l) obj;
        return Intrinsics.areEqual(this.LIZ, c202558147l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c202558147l.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c202558147l.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlsVideoPlayerStatus(isPlaying=");
        sb.append(this.LIZ);
        sb.append(", isAwemeChange=");
        sb.append(this.LIZIZ);
        sb.append(", isSeekBarChange=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C202558147l(Boolean bool, Boolean bool2, Boolean bool3, int i) {
        bool = (i & 1) != 0 ? Boolean.FALSE : bool;
        bool2 = (i & 2) != 0 ? Boolean.FALSE : bool2;
        bool3 = (i & 4) != 0 ? Boolean.FALSE : bool3;
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
    }
}
