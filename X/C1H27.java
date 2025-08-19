package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H27, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H27 {
    public C1H2G LIZ;
    public Float LIZIZ;
    public Float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1H27)) {
            return false;
        }
        C1H27 c1h27 = (C1H27) obj;
        return Intrinsics.areEqual(this.LIZ, c1h27.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1h27.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1h27.LIZJ);
    }

    public final int hashCode() {
        C1H2G c1h2g = this.LIZ;
        int iHashCode = (c1h2g == null ? 0 : c1h2g.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZJ;
        return iHashCode2 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GestureData(move=");
        sb.append(this.LIZ);
        sb.append(", rotate=");
        sb.append(this.LIZIZ);
        sb.append(", scale=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1H27() {
        this(null, null, null);
    }

    public C1H27(C1H2G c1h2g, Float f, Float f2) {
        this.LIZ = c1h2g;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
