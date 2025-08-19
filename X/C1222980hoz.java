package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hoz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1222980hoz {
    public final boolean LIZ;
    public final String LIZIZ;
    public final float LIZJ;
    public int LIZLLL;

    public C1222980hoz() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1222980hoz)) {
            return false;
        }
        C1222980hoz c1222980hoz = (C1222980hoz) obj;
        return this.LIZ == c1222980hoz.LIZ && Intrinsics.areEqual(this.LIZIZ, c1222980hoz.LIZIZ) && Float.compare(this.LIZJ, c1222980hoz.LIZJ) == 0;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMPitayaConfig(sync=");
        sb.append(this.LIZ);
        sb.append(", entrance=");
        sb.append(this.LIZIZ);
        sb.append(", pendingTimeout=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1222980hoz(int i) {
        this.LIZ = false;
        this.LIZIZ = null;
        this.LIZJ = -1.0f;
        this.LIZLLL = 1;
    }
}
