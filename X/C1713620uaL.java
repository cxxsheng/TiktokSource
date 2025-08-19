package X;

import X.C1713660uaP;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713620uaL<S extends C1713660uaP> {
    public final S LIZ;
    public final boolean LIZIZ;

    public C1713620uaL() {
        this(null, false, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1713620uaL)) {
            return false;
        }
        C1713620uaL c1713620uaL = (C1713620uaL) obj;
        return Intrinsics.areEqual(this.LIZ, c1713620uaL.LIZ) && this.LIZIZ == c1713620uaL.LIZIZ;
    }

    public final int hashCode() {
        S s = this.LIZ;
        return ((s == null ? 0 : s.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChainContext(stepContext=");
        sb.append(this.LIZ);
        sb.append(", stepFinish=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1713620uaL(C1713660uaP c1713660uaP, boolean z, int i) {
        c1713660uaP = (i & 1) != 0 ? (S) null : c1713660uaP;
        z = (i & 2) != 0 ? false : z;
        this.LIZ = (S) c1713660uaP;
        this.LIZIZ = z;
    }
}
